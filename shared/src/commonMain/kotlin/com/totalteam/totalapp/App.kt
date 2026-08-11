package com.totalteam.totalapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
@Preview
fun App() {
    MaterialTheme {
        Surface(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "TotalApp",
                    style = MaterialTheme.typography.headlineLarge,
                )

                Text(
                    text = "Разделим счёт без ошибок",
                    style = MaterialTheme.typography.bodyLarge,
                )

                Spacer(modifier = Modifier.height(32.dp))

                MenuButton("Перейти к расчётам")
                MenuButton("Перейти к оплате")
                MenuButton("Посмотреть финальный заказ")
            }
        }
    }
}

@Composable
private fun MenuButton(text: String) {
    Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(text)
    }

    Spacer(modifier = Modifier.height(12.dp))
}