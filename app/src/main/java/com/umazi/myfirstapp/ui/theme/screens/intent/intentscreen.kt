package com.umazi.myfirstapp.ui.theme.screens.intent

import android.content.Intent
import android.provider.MediaStore
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.net.toUri
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

@Composable
fun IntentScreen(navController: NavHostController) {
    val mContext = LocalContext.current

    // Professional Quantum Palette (Exactly same as Calculator)
    val mainBg = Color(0xFFF8F9FD)
    val displayGradient = Brush.linearGradient(
        colors = listOf(Color(0xFF6A11CB), Color(0xFF2575FC))
    )
    val mathGradient = Brush.linearGradient(
        colors = listOf(Color(0xFF00B4DB), Color(0xFF0083B0))
    )
    val logicGradient = Brush.linearGradient(
        colors = listOf(Color(0xFF4776E6), Color(0xFF8E54E9))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mainBg)
            .verticalScroll(rememberScrollState())
    ) {
        // Top Header Section (Matching Calculator)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .background(displayGradient),
            contentAlignment = Alignment.BottomStart
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = "QUANTUM CONNECTIVITY",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
                Text(
                    text = "System Actions",
                    color = Color.White,
                    fontSize = 44.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            // Intent Actions styled exactly like Calculator Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                IntentButton("CALL", Modifier.weight(1f), mathGradient) {
                    val intent = Intent(Intent.ACTION_DIAL)
                    intent.data = "tel:0757036970".toUri()
                    mContext.startActivity(intent)
                }
                IntentButton("SMS", Modifier.weight(1f), mathGradient) {
                    val intent = Intent(Intent.ACTION_SENDTO)
                    intent.data = "smsto:0757036970".toUri()
                    intent.putExtra("sms_body", "Hello from Quantum App!")
                    mContext.startActivity(intent)
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                IntentButton("EMAIL", Modifier.weight(1f), logicGradient) {
                    val intent = Intent(Intent.ACTION_SEND)
                    intent.type = "text/plain"
                    intent.putExtra(Intent.EXTRA_EMAIL, arrayOf("chulabaraka12148@gmail.com"))
                    mContext.startActivity(intent)
                }
                IntentButton("STK", Modifier.weight(1f), logicGradient) {
                    val intent = mContext.packageManager.getLaunchIntentForPackage("com.android.stk")
                    intent?.let { mContext.startActivity(it) }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                IntentButton("CAMERA", Modifier.weight(1f), mathGradient) {
                    val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                    mContext.startActivity(intent)
                }
                IntentButton("SHARE", Modifier.weight(1f), mathGradient) {
                    val intent = Intent(Intent.ACTION_SEND)
                    intent.type = "text/plain"
                    intent.putExtra(Intent.EXTRA_TEXT, "Quantum System Hub")
                    mContext.startActivity(Intent.createChooser(intent, "Share"))
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            
            // Back Button styled like Calculator Reset
            Button(
                onClick = { navController.popBackStack() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEB3349))
            ) {
                Text("Canncel", fontSize = 16.sp, fontWeight = FontWeight.Black, color = Color.White)
            }
        }
    }
}

@Composable
fun IntentButton(text: String, modifier: Modifier, gradient: Brush, onClick: () -> Unit) {
    Box(
        modifier = modifier
            .height(72.dp)
            .background(gradient, RoundedCornerShape(20.dp)),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = onClick,
            modifier = Modifier.fillMaxSize(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            shape = RoundedCornerShape(20.dp)
        ) {
            Text(text = text, fontSize = 28.sp, fontWeight = FontWeight.Light, color = Color.White)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun IntentScreenPreview() {
    IntentScreen(rememberNavController())
}
