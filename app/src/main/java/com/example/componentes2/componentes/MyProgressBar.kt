package com.example.componentes2.componentes

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AddCard
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


@Composable
fun MyProgressBar1() {
    Column {
        CircularProgressIndicator(
            color = Color.Red,
            strokeWidth = 10.dp
        )
        LinearProgressIndicator(
            Modifier.padding(top = 20.dp),
            color = Color.Green,
            trackColor = Color.LightGray
        )
    }
}

@Composable
fun MyProgressBar2() {
    var show by remember { mutableStateOf(false) }
    Button(onClick = { show = !show }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            var icono=Icons.Rounded.Home
            var texto=""
            if (show) {
                icono = Icons.Rounded.VisibilityOff
                texto="Ocultar"
            }
            else{
                icono = Icons.Rounded.Visibility
                texto="Mostrar"
            }
            Icon(
                imageVector = icono,
                contentDescription = texto
            )
            Text(modifier = Modifier.padding(start = 5.dp), text = texto)
        }
    }
    if (show)
        MyProgressBar1()

}







