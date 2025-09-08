@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.lab03_exploracioncomponentes

//noinspection SuspiciousImport
import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Catálogo Compose") }) },
        bottomBar = { BottomNavigationBar() }
    ) { padding ->
        LazyColumn(
            contentPadding = padding,
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item { DemoLazyRow() }
            item { DemoLazyVerticalGrid() }
            item { DemoCheckboxRadioSwitch() }
            item { DemoButtons() }
            item { DemoTextFields() }
            item { DemoProgressAndSlider() }
            item { DemoDialog() }
            item { DemoSnackBar() }
            item { DemoCardAndImage() }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewMainScreen() {
    MaterialTheme { MainScreen() }
}

@Composable
fun DemoLazyRow() {
    Text("LazyRow", fontWeight = FontWeight.Bold, fontSize = 18.sp)
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        items(5) { index ->
            Card(
                modifier = Modifier.size(80.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F7FA))
            ) {
                Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                    Text("Item $index")
                }
            }
        }
    }
}


@Composable
fun DemoLazyVerticalGrid() {
    Text("LazyVerticalGrid", fontWeight = FontWeight.Bold, fontSize = 18.sp)
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier.height(120.dp),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        items(6) { index ->
            Box(
                modifier = Modifier
                    .background(Color(0xFFFFF9C4))
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Grid $index")
            }
        }
    }
}

@Composable
fun DemoCheckboxRadioSwitch() {
    var checked by remember { mutableStateOf(false) }
    var selected by remember { mutableStateOf("A") }
    var switchOn by remember { mutableStateOf(false) }

    Column {
        Text("Checkbox, RadioButton, Switch", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = checked, onCheckedChange = { checked = it })
            Text(if (checked) "Marcado" else "Desmarcado")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = (selected == "A"), onClick = { selected = "A" })
            Text("Opción A")
            RadioButton(selected = (selected == "B"), onClick = { selected = "B" })
            Text("Opción B")
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Switch(checked = switchOn, onCheckedChange = { switchOn = it })
            Text(if (switchOn) "Encendido" else "Apagado")
        }
    }
}


@Composable
fun DemoButtons() {
    Text("Buttons", fontWeight = FontWeight.Bold, fontSize = 18.sp)
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Button(onClick = {}) { Text("Normal") }
        OutlinedButton(onClick = {}) { Text("Outlined") }
        FloatingActionButton(onClick = {}) {
            Icon(Icons.Default.Favorite, contentDescription = "Fav")
        }
    }
}

@Composable
fun DemoTextFields() {
    var text by remember { mutableStateOf("") }
    Text("TextFields", fontWeight = FontWeight.Bold, fontSize = 18.sp)
    OutlinedTextField(
        value = text,
        onValueChange = { text = it },
        label = { Text("Ingrese su nombre") },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun BottomNavigationBar() {
    NavigationBar {
        NavigationBarItem(
            selected = true,
            onClick = {},
            label = { Text("Inicio") },
            icon = { Icon(Icons.Default.Favorite, contentDescription = "Inicio") }
        )
        NavigationBarItem(
            selected = false,
            onClick = {},
            label = { Text("Perfil") },
            icon = { Icon(Icons.Default.Favorite, contentDescription = "Perfil") }
        )
    }
}

@Composable
fun DemoProgressAndSlider() {
    var sliderValue by remember { mutableFloatStateOf(0.5f) }
    Text("ProgressBar & Slider", fontWeight = FontWeight.Bold, fontSize = 18.sp)
    LinearProgressIndicator(
    progress = { sliderValue },
        color = ProgressIndicatorDefaults.linearColor,
    trackColor = ProgressIndicatorDefaults.linearTrackColor,
    strokeCap = ProgressIndicatorDefaults.LinearStrokeCap,
    )
    Spacer(Modifier.height(8.dp))
    Slider(value = sliderValue, onValueChange = { sliderValue = it })
}



@Composable
fun DemoDialog() {
    var showDialog by remember { mutableStateOf(false) }
    Text("Dialog", fontWeight = FontWeight.Bold, fontSize = 18.sp)
    Button(onClick = { showDialog = true }) { Text("Mostrar diálogo") }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                Button(onClick = { showDialog = false }) { Text("OK") }
            },
            title = { Text("Título") },
            text = { Text("Este es un diálogo de ejemplo.") }
        )
    }
}

@Composable
fun DemoSnackBar() {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    Text("SnackBar", fontWeight = FontWeight.Bold, fontSize = 18.sp)

    Column {
        Button(onClick = {
            scope.launch {
                snackbarHostState.showSnackbar("Mensaje en SnackBar")
            }
        }) { Text("Mostrar SnackBar") }

        SnackbarHost(hostState = snackbarHostState)
    }
}

@Composable
fun DemoCardAndImage() {
    Text("Card & Image", fontWeight = FontWeight.Bold, fontSize = 18.sp)
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFCDD2))
    ) {
        Column(Modifier.padding(16.dp)) {
            Text("Ejemplo de Card")
            // Reemplaza con tu recurso real
            Image(
                painter = painterResource(R.drawable.ic_menu_gallery),
                contentDescription = "Ejemplo",
                modifier = Modifier.size(64.dp)
            )
        }
    }
}
