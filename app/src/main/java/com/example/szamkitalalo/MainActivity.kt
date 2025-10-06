package com.example.szamkitalalo

import android.R
import android.media.audiofx.DynamicsProcessing
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Recomposer
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.text.isDigitsOnly
import com.example.szamkitalalo.ui.theme.SzamKitalaloTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SzamKitalaloTheme {
                MaterialTheme {
                    Kitalalo()
                }
            }
        }
    }
}

@Composable
fun Kitalalo() {
    var szam by remember { mutableStateOf(Random.nextInt(1, 101)) }
    var tipp by remember { mutableStateOf(0) }
    var relativ by remember { mutableStateOf("") }
    var gomb by remember { mutableStateOf(true) }
    var elet by remember { mutableStateOf(5) }
    if (elet == 0) {
        relativ ="Vesztettél!"
        gomb = false
        tipp = 0
    }
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    )
    {
        Text("Élet: "+ elet)
        TextField(
            value = tipp.toString(),
            onValueChange = {
                if (it.isDigitsOnly()) {
                    tipp = it.toInt()
                }
            }
        )
        Button(enabled = gomb, onClick = {
            when {
                tipp < szam -> {
                    relativ = "Nagyobb számra gondoltam!"
                    tipp = 0
                    elet--
                }

                tipp > szam -> {
                    relativ = "Kisebb számra gondoltam!"
                    tipp = 0
                    elet--

                }

                else -> {
                    relativ = "Eltaláltad, nyertél!"
                    gomb = false
                }
            }
        })
        {
            Text("Tipp")
        }
        Text(relativ)
        Button(onClick = {
            elet = 5
            szam = Random.nextInt(1, 101)
            gomb = true
            tipp = 0
        } ) {
            Text("Újrakezdés")
        }
    }
}
