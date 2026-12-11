package tf.trom.lustrum

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
private fun LabCard(title: String, content: @Composable ColumnScope.() -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            content()
        }
    }
}

@Composable
private fun Small(text: String) = Text(text, style = MaterialTheme.typography.bodySmall)

/** Atelierul: unelte experimentale. Totul rulează pe telefon. */
@Composable
fun LabScreen(vm: LustrumVm, a: Actions, close: () -> Unit, openSwipe: () -> Unit) {
    LaunchedEffect(Unit) { vm.refreshLab() }
    val list = vm.labList
    if (list != null) {
        LabList(vm, a, list)
        return
    }
    val all = vm.perms.allFiles
    val sources = remember(vm.items, all) { vm.proofSources() }
    val ritual = remember(vm.items) { vm.ritualCount() }
    val utTitle = stringResource(R.string.ut_title)
    val pfTitle = stringResource(R.string.pf_title)

    LazyColumn(Modifier.fillMaxSize().padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Row(Modifier.padding(top = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = close) { Text("← " + stringResource(R.string.back)) }
                Text("🧪 " + stringResource(R.string.lab_title), style = MaterialTheme.typography.titleLarge)
            }
            Small(stringResource(R.string.lab_intro))
            if (!vm.scanned) Small(stringResource(R.string.scan_first))
            if (vm.labBusy) Text(vm.labProgress, color = MaterialTheme.colorScheme.primary)
        }
        // 1. Jurnalul spațiului
        item {
            LabCard("📈 " + stringResource(R.string.j_title)) {
                val snaps = vm.journal
                if (snaps.size < 2) Small(stringResource(R.string.j_none))
                else {
                    val days = Journal.daysUntilFull(snaps)
                    Text(if (days != null) stringResource(R.string.j_full, days) else stringResource(R.string.j_stable))
                    val prev = snaps[snaps.size - 2]
                    Small(stringResource(R.string.j_since, fmtDate(prev.ts)))
                    Journal.growth(prev, snaps.last()).take(5).forEach { (k, d) ->
                        Small((if (d > 0) "+" else "−") + fmtSize(Math.abs(d)) + "  " + k)
                    }
                }
            }
        }
        // 2. Ritualul Lustrum
        item {
            LabCard("🏛️ " + stringResource(R.string.rit_title)) {
                Small(stringResource(R.string.rit_text))
                Button(onClick = { vm.startRitual(); openSwipe() }, enabled = ritual > 0, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(R.string.rit_start, ritual))
                }
            }
        }
        // 3. Rețete
        item {
            LabCard("📜 " + stringResource(R.string.rc_title)) {
                Small(stringResource(R.string.rc_text))
                vm.recipes.forEach { r ->
                    val found = remember(vm.items, r) { vm.recipeItems(r) }
                    TextButton(onClick = { vm.openLabList(r.name, found) }, enabled = found.isNotEmpty()) {
                        Text("${r.name} — ${found.size} · ${fmtSize(found.sumOf { it.size })}")
                    }
                }
                if (all) Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = vm::exportRecipes) { Text(stringResource(R.string.rc_export)) }
                    OutlinedButton(onClick = vm::importRecipes) { Text(stringResource(R.string.rc_import)) }
                }
            }
        }
        // 4. Poze utilitare expirate
        item {
            LabCard("🧾 " + utTitle) {
                Small(stringResource(R.string.ut_text))
                OutlinedButton(onClick = { vm.findUtility(utTitle) }, enabled = vm.scanned && !vm.labBusy, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(R.string.ut_find))
                }
            }
        }
        // 5. Carantină de probă
        item {
            LabCard("🫥 " + stringResource(R.string.q_title)) {
                if (!all) Small(stringResource(R.string.need_all))
                else {
                    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text(stringResource(R.string.q_switch), Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
                        Switch(checked = vm.useQuarantine, onCheckedChange = { vm.updateQuarantine(it) })
                    }
                    if (vm.quarFiles > 0) {
                        Small(stringResource(R.string.q_info, vm.quarFiles, fmtSize(vm.quarBytes)))
                        OutlinedButton(onClick = vm::restoreQuarantine) { Text(stringResource(R.string.q_restore)) }
                    }
                }
            }
        }
        // 6. Dovadă de copie + amprentă între dispozitive
        item {
            LabCard("🔏 " + pfTitle) {
                Small(stringResource(R.string.pf_text))
                if (!all) Small(stringResource(R.string.need_all))
                else {
                    OutlinedButton(onClick = vm::exportFingerprint, enabled = vm.scanned && !vm.labBusy, modifier = Modifier.fillMaxWidth()) {
                        Text(stringResource(R.string.pf_export))
                    }
                    if (sources.isEmpty()) Small(stringResource(R.string.pf_none))
                    sources.forEach { f ->
                        OutlinedButton(onClick = { vm.prove(f, pfTitle) }, enabled = !vm.labBusy, modifier = Modifier.fillMaxWidth()) {
                            Text(stringResource(R.string.pf_compare, f.name.ifEmpty { f.path }))
                        }
                    }
                }
            }
        }
        // 7. Chitanța de curățare
        item {
            LabCard("🧮 " + stringResource(R.string.rcp_title)) {
                Small(stringResource(R.string.rcp_text))
                Text(
                    stringResource(if (vm.receiptOk) R.string.rcp_info else R.string.rcp_broken, vm.receiptCount),
                    color = if (vm.receiptOk) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.error,
                )
                if (all) OutlinedButton(onClick = vm::exportReceipt) { Text(stringResource(R.string.rc_export)) }
            }
        }
        // 8. Predarea telefonului
        item {
            LabCard("🤝 " + stringResource(R.string.ho_title)) {
                val media = remember(vm.items) { vm.items.filter { it.category == Category.IMAGINI || it.category == Category.VIDEO } }
                val docs = remember(vm.items) { vm.items.filter { it.category == Category.DOCUMENTE } }
                Small(stringResource(R.string.ho_text))
                Text(
                    stringResource(R.string.ho_left, media.size, fmtSize(media.sumOf { it.size }), docs.size, fmtSize(docs.sumOf { it.size })),
                    style = MaterialTheme.typography.bodyMedium,
                )
                listOf(R.string.ho_s1, R.string.ho_s2, R.string.ho_s3, R.string.ho_s4, R.string.ho_s5).forEachIndexed { i, s ->
                    Small("${i + 1}. " + stringResource(s))
                }
            }
            Box(Modifier.padding(bottom = 16.dp))
        }
    }
}

@Composable
private fun LabList(vm: LustrumVm, a: Actions, list: List<Item>) {
    var confirm by remember { mutableStateOf<List<Item>?>(null) }
    val sel = vm.selected
    val chosen = list.filter { it.path in sel }
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().padding(horizontal = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = { vm.clearSelection(); vm.labList = null }) { Text("← " + stringResource(R.string.back)) }
            Text("${vm.labTitle} (${list.size})", Modifier.weight(1f), maxLines = 1, style = MaterialTheme.typography.titleSmall)
            TextButton(onClick = { vm.selected = list.map { it.path }.toSet() }, enabled = list.isNotEmpty()) {
                Text(stringResource(R.string.select_all))
            }
        }
        LazyColumn(Modifier.weight(1f)) {
            items(list, key = { it.path }) { f -> ItemRow(f, f.path in sel) { vm.toggle(f.path) } }
        }
        if (chosen.isNotEmpty()) DeleteBar(chosen) { confirm = chosen }
    }
    confirm?.let { l ->
        ConfirmDelete(l, { confirm = null }) {
            a.delete(l)
            confirm = null
        }
    }
}

/** Duel de poze: în fiecare grup de poze asemănătoare alegi câștigătoarea, două câte două. */
@Composable
fun DuelScreen(vm: LustrumVm, done: () -> Unit) {
    val groups = remember { vm.similarGroups }
    var gi by remember { mutableStateOf(0) }
    var champ by remember { mutableStateOf(0) }
    var next by remember { mutableStateOf(1) }
    var losers by remember { mutableStateOf<Set<String>>(emptySet()) }
    val doneMsg = stringResource(R.string.duel_done, losers.size)
    val g = groups.getOrNull(gi)

    fun finish(extra: Int = 0, text: String = doneMsg) {
        vm.selected = vm.selected + losers
        vm.message = text
        done()
    }
    if (g == null || champ >= g.size || next >= g.size) {
        LaunchedEffect(Unit) { finish() }
        return
    }
    fun advance() {
        if (next + 1 < g.size) next += 1
        else {
            gi += 1
            champ = 0
            next = 1
        }
    }
    Column(Modifier.fillMaxSize().padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(stringResource(R.string.duel_title, gi + 1, groups.size), style = MaterialTheme.typography.titleSmall)
        val c = g[champ]
        val n = g[next]
        DuelPhoto(c) { losers = losers + n.path; advance() }
        DuelPhoto(n) { losers = losers + c.path; champ = next; advance() }
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { finish() }, modifier = Modifier.weight(1f)) { Text("← " + stringResource(R.string.back)) }
            OutlinedButton(onClick = { advance() }, modifier = Modifier.weight(1f)) { Text(stringResource(R.string.duel_both)) }
        }
    }
}

@Composable
private fun ColumnScope.DuelPhoto(item: Item, onPick: () -> Unit) {
    val ctx = LocalContext.current
    val bmp by produceState<Bitmap?>(null, item.path) { value = withContext(Dispatchers.IO) { Thumbs.load(ctx, item, 720) } }
    Box(
        Modifier.fillMaxWidth().weight(1f).clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant).clickable { onPick() },
        contentAlignment = Alignment.BottomCenter,
    ) {
        val b = bmp
        if (b != null) Image(b.asImageBitmap(), item.name, Modifier.fillMaxSize(), contentScale = ContentScale.Fit)
        Text(
            "${item.name} · ${fmtSize(item.size)} · ${fmtDate(item.modified)}",
            Modifier.background(MaterialTheme.colorScheme.surface.copy(alpha = 0.8f)).padding(horizontal = 6.dp, vertical = 2.dp),
            maxLines = 1,
            style = MaterialTheme.typography.bodySmall,
        )
    }
}
