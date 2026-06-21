package com.ait.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ait.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyCustomLayout(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MyCustomLayout(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {

        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth().weight(1f)
        ) {
            Text("press")
        }

        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth().weight(1f)
        ) {
            Text("press")
        }

        Row(modifier = Modifier.fillMaxWidth().weight(1f)) {

            Button(
                onClick = { },
                modifier = Modifier.fillMaxHeight().weight(1f)
            ) {
                Text("press me")
            }

            Box(modifier = Modifier.weight(1f))

            Button(
                onClick = { },
                modifier = Modifier.fillMaxHeight().weight(1f)
            ) {
                Text("press me")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MyCustomLayoutPreview() {
    MyApplicationTheme {
        MyCustomLayout()
    }
}
