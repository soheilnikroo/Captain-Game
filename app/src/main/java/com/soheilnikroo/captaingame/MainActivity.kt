package com.soheilnikroo.captaingame

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.soheilnikroo.captaingame.ui.theme.CaptaingameTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CaptaingameTheme {
                Surface(modifier = Modifier.fillMaxSize(),color= MaterialTheme.colorScheme.background) {
                    CaptainGame()
                }
            }
        }
    }


    @Composable
    fun CaptainGame(){
        var treasure by  remember  { mutableIntStateOf(0) }
        var direction by remember { mutableStateOf("North") }
        var stormOrTheTreasure by remember { mutableStateOf("") }


        fun calculateState(){
            if(Random.nextBoolean()){
                treasure+=1
                stormOrTheTreasure = "Found a Treasure"
            }else{
                stormOrTheTreasure = "Storm A Head"
            }
        }
        Column {
            Spacer(modifier = Modifier.height(32.dp))
            Text("Treasures found $treasure")
            Text("Current Direction: $direction")
            Text(stormOrTheTreasure)
            Button(onClick = {
                direction = "East"
                calculateState()
            }) {
                Text("sail East")
            }
            Button(onClick = {
                direction = "West"
                calculateState()
            }) {
                Text("sail West")
            }
            Button(onClick = {
                direction = "North"
                calculateState()
            }) {
                Text("sail North")
            }
            Button(onClick = {
                direction = "South"
                calculateState()
            }) {
                Text("sail South")
            }
        }
    }
}
