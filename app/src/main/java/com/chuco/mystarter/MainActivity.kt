package com.chuco.mystarter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.chuco.mystarter.ui.theme.MystarterTheme
import kotlinx.coroutines.launch

// Experimentales
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.FlowColumn
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.ExperimentalFoundationApi

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MystarterTheme {
                Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    DemosHub()
                }
            }
        }
    }
}

/* ---------- HUB DE DEMOS ---------- */
@Composable
fun DemosHub() {
    val demos = listOf(
        "Scaffold", "Surface", "LazyColumn", "LazyRow", "LazyVerticalGrid",
        "ConstraintLayout (placeholder)", "Chip", "BackdropScaffold (placeholder)",
        "FlowRow", "FlowColumn",
        "AlertDialog", "Card", "Checkbox", "FloatingActionButton", "Icon", "Image",
        "Progress", "RadioButton", "Slider", "Spacer", "Switch", "TopAppBar",
        "NavigationBar", "Dialog", "Divider", "DropdownMenu", "NavigationRail",
        "OutlinedTextField", "Pager", "Snackbar", "TabRow", "Tooltip (placeholder)"
    )
    var selected by remember { mutableStateOf(demos.first()) }

    Column(Modifier.fillMaxSize()) {
        CenterAlignedTopAppBar(title = { Text("Exploración de Componentes") })
        Divider()
        Row(Modifier.fillMaxWidth().padding(8.dp)) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(demos) { label ->
                    AssistChip(
                        onClick = { selected = label },
                        label = { Text(label) },
                        leadingIcon = { Icon(Icons.Default.Check, null) }
                    )
                    Spacer(Modifier.width(4.dp))
                }
            }
        }
        Divider()
        Box(Modifier.fillMaxSize().padding(12.dp)) {
            when (selected) {
                "Scaffold" -> DemoScaffold()
                "Surface" -> DemoSurface()
                "LazyColumn" -> DemoLazyColumn()
                "LazyRow" -> DemoLazyRow()
                "LazyVerticalGrid" -> DemoLazyVerticalGrid()
                "ConstraintLayout (placeholder)" -> DemoConstraintPlaceholder()
                "Chip" -> DemoChip()
                "BackdropScaffold (placeholder)" -> DemoBackdropPlaceholder()
                "FlowRow" -> DemoFlowRow()
                "FlowColumn" -> DemoFlowColumn()
                "AlertDialog" -> DemoAlertDialog()
                "Card" -> DemoCard()
                "Checkbox" -> DemoCheckbox()
                "FloatingActionButton" -> DemoFab()
                "Icon" -> DemoIcon()
                "Image" -> DemoImage()
                "Progress" -> DemoProgress()
                "RadioButton" -> DemoRadio()
                "Slider" -> DemoSlider()
                "Spacer" -> DemoSpacer()
                "Switch" -> DemoSwitch()
                "TopAppBar" -> DemoTopAppBar()
                "NavigationBar" -> DemoBottomNavigation()
                "Dialog" -> DemoDialog()
                "Divider" -> DemoDivider()
                "DropdownMenu" -> DemoDropdownMenu()
                "NavigationRail" -> DemoNavigationRail()
                "OutlinedTextField" -> DemoOutlinedTextField()
                "Pager" -> DemoPager()
                "Snackbar" -> DemoSnackbar()
                "TabRow" -> DemoTabRow()
                "Tooltip (placeholder)" -> DemoTooltipPlaceholder()
            }
        }
    }
}

/* ---------- CONTENEDORES ---------- */

@Composable
fun DemoScaffold() {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Scaffold") }) },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                scope.launch { snackbarHostState.showSnackbar("FAB pressed") }
            }) { Icon(Icons.Default.Check, null) }
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { inner ->
        Column(Modifier.padding(inner).padding(16.dp)) {
            Text("Estructura base con slots (topBar, FAB, snackbar, etc.)")
        }
    }
}

@Composable
fun DemoSurface() {
    Column(Modifier.fillMaxWidth().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(
            tonalElevation = 4.dp,
            shadowElevation = 8.dp,
            shape = MaterialTheme.shapes.medium,
            color = MaterialTheme.colorScheme.secondaryContainer
        ) {
            Text("Surface con elevación y color", Modifier.padding(16.dp))
        }
    }
}

@Composable
fun DemoLazyColumn() {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), contentPadding = PaddingValues(16.dp)) {
        items((0..19).toList()) { i ->
            Text("Item #$i", fontSize = 18.sp)
            Divider()
        }
    }
}

@Composable
fun DemoLazyRow() {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), contentPadding = PaddingValues(16.dp)) {
        items((0..9).toList()) { i ->
            Surface(Modifier.size(80.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                Box(contentAlignment = Alignment.Center) { Text("Card $i") }
            }
        }
    }
}

@Composable
fun DemoLazyVerticalGrid() {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier.fillMaxWidth().height(240.dp),
        contentPadding = PaddingValues(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items((0..11).toList()) { i ->
            Surface(Modifier.height(70.dp), color = MaterialTheme.colorScheme.tertiaryContainer) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Cell $i")
                }
            }
        }
    }
}

@Composable
fun DemoConstraintPlaceholder() {
    Text(
        "ConstraintLayout requiere la librería constraintlayout-compose. " +
                "Úsalo para posicionamiento con restricciones (start/linkTo, etc.)."
    )
}

@Composable
fun DemoBackdropPlaceholder() {
    Text("BackdropScaffold es de Material (no M3) / accompanist. Muestra un back layer y front layer.")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DemoFlowRow() {
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        repeat(8) { AssistChip(onClick = {}, label = { Text("Chip $it") }) }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DemoFlowColumn() {
    FlowColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        repeat(4) { ElevatedButton(onClick = {}) { Text("Btn $it") } }
    }
}

/* ---------- CONTROLES ---------- */

@Composable
fun DemoAlertDialog() {
    var open by remember { mutableStateOf(true) }
    if (open) {
        AlertDialog(
            onDismissRequest = { open = false },
            confirmButton = { TextButton({ open = false }) { Text("OK") } },
            dismissButton = { TextButton({ open = false }) { Text("Cancel") } },
            title = { Text("AlertDialog") },
            text = { Text("Diálogos modales simples.") }
        )
    } else {
        Text("Cierra/abre el diálogo con estado.")
    }
}

@Composable fun DemoCard() {
    Card {
        Column(Modifier.padding(16.dp)) {
            Text("Card", fontWeight = FontWeight.Bold)
            Text("Contenedor con elevación y forma.")
        }
    }
}

@Composable
fun DemoCheckbox() {
    var checked by remember { mutableStateOf(false) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Checkbox(checked, onCheckedChange = { checked = it })
        Text(if (checked) "Checked" else "Unchecked", Modifier.padding(start = 8.dp))
    }
}

@Composable fun DemoFab() { FloatingActionButton(onClick = {}) { Icon(Icons.Default.Check, null) } }
@Composable fun DemoIcon() { Icon(Icons.Default.Settings, contentDescription = null) }

@Composable
fun DemoImage() {
    Box(Modifier.size(140.dp).background(Color.LightGray), contentAlignment = Alignment.Center) {
        Text("Image placeholder")
    }
}

@Composable
fun DemoProgress() {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        LinearProgressIndicator(progress = 0.6f)
        CircularProgressIndicator()
    }
}

@Composable
fun DemoRadio() {
    var choice by remember { mutableStateOf("A") }
    Column {
        listOf("A","B","C").forEach {
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = choice == it, onClick = { choice = it })
                Text("Opción $it")
            }
        }
    }
}

@Composable
fun DemoSlider() {
    var value by remember { mutableStateOf(0.3f) }
    Column {
        Slider(value, onValueChange = { value = it })
        Text("Valor: ${"%.2f".format(value)}")
    }
}

@Composable
fun DemoSpacer() {
    Column {
        Text("Arriba")
        Spacer(Modifier.height(24.dp))
        Text("Debajo (con 24dp de separación)")
    }
}

@Composable
fun DemoSwitch() {
    var on by remember { mutableStateOf(true) }
    Row(verticalAlignment = Alignment.CenterVertically) {
        Switch(on, onCheckedChange = { on = it })
        Text(if (on) "ON" else "OFF", Modifier.padding(start = 8.dp))
    }
}

@Composable
fun DemoTopAppBar() {
    CenterAlignedTopAppBar(
        title = { Text("TopAppBar (M3)") },
        actions = { IconButton(onClick = {}) { Icon(Icons.Default.Settings, null) } }
    )
}

@Composable
fun DemoBottomNavigation() {
    var selected by remember { mutableStateOf(0) }
    NavigationBar {
        listOf("Home", "Settings").forEachIndexed { i, label ->
            NavigationBarItem(
                selected = selected == i,
                onClick = { selected = i },
                icon = { Icon(if (i == 0) Icons.Default.Home else Icons.Default.Settings, null) },
                label = { Text(label) }
            )
        }
    }
}

@Composable
fun DemoDialog() {
    var open by remember { mutableStateOf(true) }
    if (open) {
        Dialog(onDismissRequest = { open = false }) {
            Surface(shape = MaterialTheme.shapes.medium) {
                Column(Modifier.padding(16.dp)) {
                    Text("Dialog custom content")
                    Spacer(Modifier.height(8.dp))
                    Button({ open = false }) { Text("Cerrar") }
                }
            }
        }
    } else Text("Dialog cerrado")
}

@Composable
fun DemoDivider() {
    Column {
        Text("Encima")
        Divider()
        Text("Debajo")
    }
}

@Composable
fun DemoDropdownMenu() {
    var expanded by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf("Elegir…") }
    Box {
        OutlinedButton(onClick = { expanded = true }) { Text(selected) }
        DropdownMenu(expanded, onDismissRequest = { expanded = false }) {
            listOf("Uno","Dos","Tres").forEach {
                DropdownMenuItem(text = { Text(it) }, onClick = { selected = it; expanded = false })
            }
        }
    }
}

@Composable
fun DemoNavigationRail() {
    var sel by remember { mutableStateOf(0) }
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        NavigationRail {
            listOf("A","B","C").forEachIndexed { i, label ->
                NavigationRailItem(
                    selected = sel == i,
                    onClick = { sel = i },
                    icon = { Icon(Icons.Default.Home, null) },
                    label = { Text(label) }
                )
            }
        }
        Text("Contenido a la derecha del rail", Modifier.padding(16.dp))
    }
}

@Composable
fun DemoOutlinedTextField() {
    var text by remember { mutableStateOf("") }
    OutlinedTextField(value = text, onValueChange = { text = it }, label = { Text("Nombre") })
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun DemoPager() {
    val pagerState = rememberPagerState(pageCount = { 3 })
    val colors = listOf(Color(0xFFB3E5FC), Color(0xFFC8E6C9), Color(0xFFFFF9C4))
    Column {
        HorizontalPager(state = pagerState, modifier = Modifier.height(160.dp)) { page ->
            Box(
                Modifier.fillMaxSize().background(colors[page]),
                contentAlignment = Alignment.Center
            ) { Text("Página $page") }
        }
        Text("Pager de foundation (no accompanist).")
    }
}

@Composable
fun DemoSnackbar() {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    Column {
        Button(onClick = { scope.launch { snackbarHostState.showSnackbar("Hola Snackbar") } }) {
            Text("Mostrar")
        }
        SnackbarHost(snackbarHostState)
    }
}

@Composable
fun DemoTabRow() {
    var tab by remember { mutableStateOf(0) }
    val tabs = listOf("Info","Fotos","Ajustes")
    Column {
        TabRow(selectedTabIndex = tab) {
            tabs.forEachIndexed { i, title ->
                Tab(selected = tab == i, onClick = { tab = i }, text = { Text(title) })
            }
        }
        Box(Modifier.fillMaxWidth().height(120.dp), contentAlignment = Alignment.Center) {
            Text("Contenido de '${tabs[tab]}'")
        }
    }
}

@Composable
fun DemoTooltipPlaceholder() { Text("Tooltip (M3) requiere TooltipBox/PlainTooltip… Placeholder.") }

/* ---------- PREVIEW DEL HUB ---------- */
@Preview(showBackground = true, widthDp = 420, heightDp = 820)
@Composable
fun PreviewHub() {
    MystarterTheme { DemosHub() }
}
