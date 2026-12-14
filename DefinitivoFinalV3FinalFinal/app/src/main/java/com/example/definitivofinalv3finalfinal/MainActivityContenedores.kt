package com.example.definitivofinalv3finalfinal

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.definitivofinalv3finalfinal.ui.theme.DefinitivoFinalV3FinalFinalTheme

class MainActivityContenedores : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DefinitivoFinalV3FinalFinalTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MiComposable(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MiComposable(modifier: Modifier = Modifier) {
//    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.SpaceEvenly, horizontalAlignment = Alignment.CenterHorizontally) {
//        Text(
//            text = "Hello",
//            modifier = modifier.background(Color.Magenta).fillMaxSize().weight(1f)
//        )
//
//        Text(
//            text = "Hello",
//            modifier = modifier.background(MaterialTheme.colorScheme.secondary).fillMaxSize().weight(2f)
//        )
//
//        Text(
//            text = "Hello",
//            modifier = modifier.background(Color.Magenta).fillMaxSize().weight(1f)
//        )
//    }

//    Row(modifier = Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceEvenly) {
//        Text(
//            text = "Boris Pink",
//            modifier = modifier.background(Color.Magenta).fillMaxSize().weight(1f)
//        )
//
//        Text(
//            text = "Yasuho",
//            modifier = modifier.background(MaterialTheme.colorScheme.secondary).fillMaxSize().weight(2f)
//        )
//
//        Text(
//            text = "Electric Chair",
//            modifier = modifier.background(Color.Magenta).fillMaxSize().weight(1f)
//        )
//    }
//}

    Row (
        modifier = modifier
            .fillMaxSize()
            .horizontalScroll(rememberScrollState())
    ){
        repeat(30) { i ->
            Text(
                text = "elemento $i",
                modifier = modifier.padding(8.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    DefinitivoFinalV3FinalFinalTheme {
        MiComposable()
    }
}