package tf.trom.lustrum

import android.Manifest
import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import android.provider.Settings
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.IntentSenderRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import android.os.Bundle

class MainActivity : ComponentActivity() {

    private val vm: LustrumVm by viewModels()

    private val deleteLauncher = registerForActivityResult(
        ActivityResultContracts.StartIntentSenderForResult()
    ) { r ->
        if (r.resultCode == RESULT_OK) vm.removed(vm.pendingDelete, vm.useTrash) else vm.message = getString(R.string.vm_cancelled)
        vm.pendingDelete = emptyList()
    }

    private val permLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { refreshPerms() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Scheduler.apply(this, vm.autoDays)
        val actions = Actions(
            requestMedia = {
                permLauncher.launch(
                    if (Build.VERSION.SDK_INT >= 33) arrayOf(
                        Manifest.permission.READ_MEDIA_IMAGES,
                        Manifest.permission.READ_MEDIA_VIDEO,
                        Manifest.permission.READ_MEDIA_AUDIO,
                    ) else arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
                )
            },
            openAllFiles = {
                startActivity(
                    Intent(
                        Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION,
                        Uri.parse("package:$packageName")
                    )
                )
            },
            openUsage = { startActivity(Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS)) },
            delete = this::requestDelete,
            appSettings = { pkg ->
                startActivity(
                    Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, Uri.fromParts("package", pkg, null))
                )
            },
            uninstall = { pkg ->
                startActivity(Intent(Intent.ACTION_DELETE, Uri.parse("package:$pkg")))
            },
            requestNotif = {
                if (Build.VERSION.SDK_INT >= 33 && !granted(Manifest.permission.POST_NOTIFICATIONS)) {
                    permLauncher.launch(arrayOf(Manifest.permission.POST_NOTIFICATIONS))
                }
            },
            // Doar la apăsare: browserul deschide o adresă fixă; aplicația nu are INTERNET.
            openReleases = {
                try {
                    startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://github.com/chiuta/LUSTRUM/releases")))
                } catch (e: ActivityNotFoundException) {
                    vm.message = getString(R.string.update_fail)
                }
            },
        )
        setContent { LustrumTheme { LustrumApp(vm, actions) } }
    }

    override fun onResume() {
        super.onResume()
        refreshPerms()
        vm.refreshTrash()
        vm.refreshFreed()
    }

    private fun granted(p: String) = checkSelfPermission(p) == PackageManager.PERMISSION_GRANTED

    private fun refreshPerms() {
        val media = if (Build.VERSION.SDK_INT >= 33) granted(Manifest.permission.READ_MEDIA_IMAGES)
        else granted(Manifest.permission.READ_EXTERNAL_STORAGE)
        vm.perms = Perms(
            media = media,
            allFiles = Environment.isExternalStorageManager(),
            usage = Apps.hasUsageAccess(this),
        )
    }

    /** Fișierele din MediaStore se șterg printr-o cerere de sistem; restul direct. */
    private fun requestDelete(items: List<Item>) {
        val (withUri, files) = items.partition { it.uri != null }
        if (files.isNotEmpty()) vm.deleteFiles(files)
        if (withUri.isNotEmpty()) {
            vm.pendingDelete = withUri
            val uris = withUri.map { it.uri!! }
            val pi = if (vm.useTrash) MediaStore.createTrashRequest(contentResolver, uris, true)
            else MediaStore.createDeleteRequest(contentResolver, uris)
            deleteLauncher.launch(IntentSenderRequest.Builder(pi.intentSender).build())
        }
    }
}
