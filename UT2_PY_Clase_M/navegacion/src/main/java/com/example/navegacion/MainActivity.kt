package com.example.navegacion

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.navegacion.ui.theme.UT2_PY_Clase_MTheme
import org.w3c.dom.Text
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

        }
    }
} //Fin de MainActivity

data object Inicio: NavKey
data class Mensaje(val texto: String): NavKey

//Crear PantallaInicio y su preview
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PantallaInicio(onVerTexto: (String) -> Unit) {

    var mensaje by rememberSaveable { mutableStateOf("") }

    UT2_PY_Clase_MTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Navegación de Iván") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier.padding(innerPadding).padding(16.dp).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth(),
                    value = mensaje,
                    label = { Text("Escribe un mensaje") },
                    onValueChange = { mensaje = it },
                    singleLine = true
                )

                Button(onClick = {onVerTexto(mensaje)}) {
                    Text("Ver mi texto")
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun PantallaInicioPreview() {
    PantallaInicio(onVerTexto = {})

}

//Crear PantallaMensaje y su preview
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PantallaMensaje(
    mensaje: String,
    onVolver: () -> Unit,
    onAcerca: () -> Unit
) {
    UT2_PY_Clase_MTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Pantalla de Mensaje") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier.padding(innerPadding).padding(16.dp).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Has escrito $mensaje")

                Button(onClick = onVolver) {
                    Text("Volver")
                }
                
                Button(onClick = onAcerca) {
                    Text("Acerca de...")
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun PantallaMensajePreview() {
    PantallaMensaje("Mi mensaje", onAcerca = {}, onVolver = {})
}

//Crear PantallaAcerca y su preview
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PantallaAcerca() {
    UT2_PY_Clase_MTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Pantalla Acerca de") },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer,
                        titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier.padding(innerPadding).padding(16.dp).fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Button(onClick = {}) {
                    Text("Volver")
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun PantallaAcercaPreview() {
    PantallaAcerca()
}