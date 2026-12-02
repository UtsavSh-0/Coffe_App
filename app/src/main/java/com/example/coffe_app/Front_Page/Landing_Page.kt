package com.example.coffe_app.Front_Page

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import com.example.coffe_app.R
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true,showSystemUi = true)
@Composable
    fun Land(modifier:Modifier= Modifier) {
        Row(
            modifier= Modifier.fillMaxSize().background(color=Color.Black)
        ){
    Column(
        modifier=Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.coffe_1),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth().size(600.dp)
        )
        Column(
            modifier=Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,

        ) {
            Text(
                text = "Fall in Love with Coffee in Blissful Delight!",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth(),
textAlign = androidx.compose.ui.text.style.TextAlign.Center
                )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "Welcome to our coffee corner, where every cup is a delight for you",
                color = Color.White,
                fontWeight = FontWeight.Light,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = {},
                modifier = Modifier.fillMaxWidth().height(70.dp).padding(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFF8C42))
                ) {
                Text(
                    text="Get Started",
                    fontWeight = FontWeight.Light,
                    color = Color.White
                )
            }
        }
    }
        }}