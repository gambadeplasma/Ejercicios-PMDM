package com.example.contador

import android.os.Bundle
import android.util.Log
import android.util.Patterns
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.contador.ui.theme.UT2_PY_Clase_MTheme

/*
1. Girar la pantalla
La pantalla se pausa, se para, se destruye, se inicia de nuevo y se resume.

2. Ir a inicio y volver
La pantalla se pausa y se para al cerrarla; luego se reinicia, se inicia de nuevo y se resume.

3. Recientes, otra app y volver
La pantalla se pausa, se para, se reinicia, se inicia y se resume.

4. Bloquear y desbloquear
Al apagar se pausa y se para; al encender se reinicia, se inicia y se resume.
 */
class MainActivityContador : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Log.d("Contador", "onCreate")
        setContent {
            pantallaContador()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("Ciclo-Iván", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("Ciclo-Iván", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("Ciclo-Iván", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("Ciclo-Iván", "onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("Ciclo-Iván", "onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("Ciclo-Iván", "onDestroy")
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun GreetingPreview() {
    Contador()
}

@Preview
@Composable
fun pantallaContador() {
    UT2_PY_Clase_MTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Contador(modifier = Modifier.padding(innerPadding))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Contador(modifier: Modifier = Modifier) {

    Log.d("Ciclo-Iván", "Se ejecuta Contador")

    var numero by rememberSaveable { mutableStateOf(0) }
    var pulsaciones by rememberSaveable { mutableStateOf(0) }

    Scaffold(
        modifier = Modifier.fillMaxSize()

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .imePadding() //Para que el teclado no tape elementos
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Contador de Iván", style = MaterialTheme.typography.headlineMedium)

            Text("$numero", style = MaterialTheme.typography.headlineLarge, color = if (numero < 0) MaterialTheme.colorScheme.error else Color.Black)

            Row(
                horizontalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Button(onClick = {
                    numero++
                    pulsaciones++
                }) {
                    Text(text = "Sumar")
                }

                Button(onClick = {
                    numero--
                    pulsaciones++
                }) {
                    Text(text = "Restar")
                }
            }

            OutlinedButton(onClick = {
                numero = 0
                pulsaciones++
            }) {
                Text(text = "Reiniciar")
            }

            Text("Pulsaciones de Iván: $pulsaciones")
        }
    }
}
