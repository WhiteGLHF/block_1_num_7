package com.example.num7

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.num7.ui.theme.Num7Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Scaffold(modifier = Modifier.padding(5.dp,25.dp)) {
                date("Андрей", "Андреевич", "Лукашин", "+7 496 234 14 64", "Москва, ул. Большая Никитская, д. 32, кв. 1")
            }

        }
    }
}


/*@Composable
fun date(name: String, surname: String, second_name:String, number: String, adress: String){
    Column(modifier = Modifier
        .background(Color.LightGray)
        .height(110.dp)
        .fillMaxWidth()
        .padding(5.dp)
        ,horizontalAlignment = Alignment.CenterHorizontally){
        Text(text = "Имя - $name", fontSize = 14.sp)
        Text(text = "Отчество - $surname", fontSize = 14.sp)
        Text(text = "Фамилия - $second_name", fontSize = 14.sp)
        Text(text = "Телефон - $number", fontSize = 14.sp)
        Text(text = "Адрес - $adress", fontSize = 14.sp)
    }
}*/

/*@Composable
fun date(name: String, surname: String, second_name:String, number: String, adress: String) {
    Column(modifier = Modifier
        .padding(top = 25.dp), horizontalAlignment = Alignment.Start){
        Text(text = "Имя - $name", fontSize = 14.sp)
        Text(text = "Отчество - $surname", fontSize = 14.sp)
        Text(text = "Фамилия - $second_name", fontSize = 14.sp)
        Text(text = "Телефон - $number", fontSize = 14.sp)
        Text(text = "Адрес - $adress", fontSize = 14.sp)
    }
}*/

@Composable
fun date(name: String, surname: String, second_name:String, number: String, adress: String) {
    Row(modifier = Modifier
        .padding(5.dp, 25.dp)
        .background(Color.LightGray)
        .size(370.dp, 110.dp)
        .fillMaxHeight()) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "Имя - $name", fontSize = 14.sp)
            Text(text = "Отчество - $surname", fontSize = 14.sp)
            Text(text = "Фамилия - $second_name", fontSize = 14.sp)
            Text(text = "Телефон - $number", fontSize = 14.sp)
            Text(text = "Адрес - $adress", fontSize = 14.sp)
        }
    }
}

