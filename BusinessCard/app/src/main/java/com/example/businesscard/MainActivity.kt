package com.example.businesscard

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    BusinessCard()
                }
            }
        }
    }
}

@Composable
fun BusinessCard() {
    Column (
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxWidth()
            .fillMaxHeight()
            .background(color = Color(0xFFD2E8D4)))
    {
        val image = painterResource(R.drawable.android_logo)
        Image(painter = image, contentDescription = null, modifier = Modifier
            .height(120.dp)
            .width(120.dp)
            .background(color = Color(0xFF073042)))
        Text(
            text = stringResource(R.string.top_name),
            fontSize = 48.sp,
            fontWeight = FontWeight.Light,
            color = Color.Black,
            modifier = Modifier
                .padding(top = 4.dp)
        )
        Text(
            text = stringResource(R.string.top_title),
            fontSize = 16.sp,
            fontWeight = Bold,
            color = Color(0xFF006833)
        )
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxWidth()
                .offset(y = 150.dp)
                .padding(bottom = 40.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 40.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.baseline_call_24),
                    contentDescription = null,
                    tint = Color(0xFF006D3B),
                    modifier = Modifier
                        .padding(start = 60.dp)
                )
                Text(
                    text = stringResource(R.string.bot_phone_num),
                    textAlign = TextAlign.Left,
                    color = Color.Black,
                    modifier = Modifier
                        .padding(start = 20.dp)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 40.dp)
                    .padding(top = 20.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.baseline_share_24),
                    contentDescription = null,
                    tint = Color(0xFF006D3B),
                    modifier = Modifier
                        .padding(start = 60.dp)
                )
                Text(
                    text = stringResource(R.string.bot_social_handle),
                    textAlign = TextAlign.Left,
                    color = Color.Black,
                    modifier = Modifier
                        .padding(start = 20.dp)
                )
            }
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 40.dp)
                    .padding(top = 20.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.baseline_email_24),
                    contentDescription = null,
                    tint = Color(0xFF006D3B),
                    modifier = Modifier
                        .padding(start = 60.dp)
                )
                Text(
                    text = stringResource(R.string.bot_mail_addr),
                    color = Color.Black,
                    textAlign = TextAlign.Left,
                    modifier = Modifier
                        .padding(start = 20.dp)
                )
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BusinessCardTheme {
        BusinessCard()
    }
}