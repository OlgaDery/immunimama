package com.yycscholars.immunimama

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material3.Button
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                // A surface container using the 'background' color from the theme
                Surface(color = MaterialTheme.colorScheme.background) {
                    MainScreen("ImmuniMama")
                }
            }
        }
    }
}

@Composable
fun MainScreen(name: String) {
    Column {
        Text(text = "Hello $name! This will be you app!!!!.")

        Text(text = "Our app is the best in the universe.")

        Button(onClick = {}) {
            "Click me to see more"
        }
    }
}
@Composable
fun Introscreen(){
    Column {
        Text(text = "Welcome to ImmuniMama, an app to support Immunodeficient pregnant women!")
        Text(text = "Which type of immunodeficiency do you have?")
        FilterChip(
            selected = false,
            onClick = {},
            label = { Text("Primary immunodeficiency") }
        )
        FilterChip(
            selected = true,
            onClick = {},
            label = { Text("Secondary immunodeficiency") }
        )


    }
}
@Composable
fun MainScreen1(name: String) {
    Column {
        Icon(
            imageVector = Icons.Default.AccountCircle,
            contentDescription = "Account Icon",
            modifier = Modifier.background(Color.Yellow)
        )

        Text(text = "Our app is the best in the universe.")

        FilterChip(
            selected = false,
            onClick = {},
            label = { Text("Filter Chip") }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {

    MainScreen(
        "ImmuniMama"
    )

}

@Preview(showBackground = true)
@Composable
fun Default1Preview() {

//    MainScreen1(
//        "ImmuniMama"
//    )
    Introscreen(
        //name= "ImmuniMama"
    )

}