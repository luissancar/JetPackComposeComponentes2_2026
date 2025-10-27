package com.example.componentes2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.componentes2.componentes.MyCheckBox
import com.example.componentes2.componentes.MyIcon
import com.example.componentes2.componentes.MyProgressBar1
import com.example.componentes2.componentes.MyProgressBar2
import com.example.componentes2.componentes.MyProgressBar3
import com.example.componentes2.componentes.MySwitch
import com.example.componentes2.ui.theme.Componentes2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Componentes2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column (modifier = modifier){
        //MyIcon()
        //MyProgressBar2()
        //MyProgressBar3()
        //MySwitch()
        MyCheckBox()
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Componentes2Theme {
        Greeting("Android")
    }
}