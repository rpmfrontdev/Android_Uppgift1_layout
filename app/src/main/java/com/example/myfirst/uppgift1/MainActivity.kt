package com.example.myfirst.uppgift1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myfirst.uppgift1.ui.theme.Uppgift1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Uppgift1Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Mathscreen()
                }
            }
        }
    }
}

@Composable
fun Mathscreen() {

    var mathtotal by remember { mutableStateOf(0) }

    fun docalc(calctype : String) {

            if(calctype == "plus") {
                mathtotal = mathtotal + 1
            }
            if(calctype == "minus") {
                mathtotal = mathtotal - 1
            }
    }

    Column(modifier = Modifier
        .fillMaxSize()
        .background(Color.Cyan)
        .padding(end = 10.dp, top = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {

        Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier
            .fillMaxWidth()
            .background(Color.Green)
            ) {

            Text("UPPGIFT1",
                fontSize = 50.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(20.dp)
        )}

        Column(modifier = Modifier
            .fillMaxSize()
            .background(Color.Cyan)
            .padding(bottom = 50.dp, top = 50.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceEvenly) {

            Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)) {
                if(mathtotal <= 10) {
                    Button(onClick = {
                        docalc("plus")
                    }, colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red,
                        contentColor = Color.White)
                    ) {
                        Text("PLUS", fontSize = 20.sp, fontWeight = FontWeight.Bold
                        )

                    }
                }

            }


            Text("$mathtotal",
                fontSize = 100.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(vertical = 20.dp)
            )

            Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 20.dp)) {

                if(mathtotal >0){
                    Button(onClick = {
                        docalc("minus")
                    }, colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Red,
                        contentColor = Color.White)) {
                        Text("MINUS", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                }


            }

        }

    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Uppgift1Theme {
        Mathscreen()
    }
}