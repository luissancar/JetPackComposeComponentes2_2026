package com.example.componentes2.componentes

import androidx.compose.foundation.layout.Row
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment

@Composable
fun MyIcon() {
    Button(onClick = { /*TODO*/ }) {
        Row(verticalAlignment = Alignment.CenterVertically){
            Icon(
                imageVector = Icons.Rounded.Home,
                contentDescription = "Home"
            )
            Text(
                text = "Home"
            )

        }
    }
}