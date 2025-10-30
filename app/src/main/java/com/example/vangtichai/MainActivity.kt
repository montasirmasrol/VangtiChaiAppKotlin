package com.example.vangtichai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vangtichai.ui.theme.VangtiChaiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            VangtiChaiTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    VangtiChaiApp()
                }
            }
        }
    }
}

@Composable
fun VangtiChaiApp() {
    var amount by rememberSaveable { mutableIntStateOf(0) }

    Column(
        modifier = Modifier.padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "VangtiChai",
            style = MaterialTheme.typography.headlineLarge
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = stringResource(R.string.taka_label), style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = amount.toString(), style = MaterialTheme.typography.headlineMedium)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.weight(1f)) {
                NotesBreakdown(amount)
            }
            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Keypad(onAmountChanged = { newAmount -> amount = newAmount }, amount = amount)
            }
        }
    }
}

@Composable
fun Keypad(onAmountChanged: (Int) -> Unit, amount: Int) {
    val buttons = listOf(
        "1", "2", "3",
        "4", "5", "6",
        "7", "8", "9",
        "C", "0", ""
    )

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        buttons.chunked(3).forEach { rowButtons ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                rowButtons.forEach { buttonText ->
                    Button(
                        modifier = Modifier.weight(1f),
                        onClick = {
                            when (buttonText) {
                                "C" -> onAmountChanged(0)
                                "" -> {}
                                else -> onAmountChanged(try {
                                    val newAmount = "$amount$buttonText".toInt()
                                    if (newAmount > 1000000) amount else newAmount
                                } catch (_: NumberFormatException) {
                                    amount
                                })
                            }
                        }
                    ) {
                        Text(text = buttonText)
                    }
                }
            }
        }
    }
}

@Composable
fun NotesBreakdown(amount: Int) {
    val notes = listOf(500, 100, 50, 20, 10, 5, 2, 1)
    var remaining = amount

    Column {
        if (amount == 0) {
            notes.forEach { note ->
                Text(text = "৳$note x 0")
            }
        } else {
            notes.forEach { note ->
                val count = remaining / note
                Text(text = "৳$note x $count")
                remaining %= note
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    VangtiChaiTheme {
        VangtiChaiApp()
    }
}
