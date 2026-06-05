package com.umazi.myfirstapp.ui.theme.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.umazi.myfirstapp.R
import com.umazi.myfirstapp.navigation.ROUTE_CALCULATOR
import com.umazi.myfirstapp.navigation.ROUTE_INTENT
import com.umazi.myfirstapp.navigation.ROUTE_REGISTER

@Composable
fun HomeScreen(navController: NavHostController) {
    // Professional Quantum Palette
    val mainBg = Color(0xFFF8F9FD)
    val displayGradient = Brush.linearGradient(
        colors = listOf(Color(0xFF6A11CB), Color(0xFF2575FC))
    )
    val logicGradient = Brush.linearGradient(
        colors = listOf(Color(0xFF4776E6), Color(0xFF8E54E9))
    )
    val mathGradient = Brush.linearGradient(
        colors = listOf(Color(0xFF00B4DB), Color(0xFF0083B0))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mainBg)
            .verticalScroll(rememberScrollState())
    ) {
        // Quantum Header Section
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(displayGradient, RoundedCornerShape(bottomStart = 50.dp, bottomEnd = 50.dp))
                .padding(28.dp),
            contentAlignment = Alignment.BottomStart
        ) {
            Column {
                Text(
                    text = "MANCHESTER CITY FC",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
                Text(
                    text = "Welcome Citizens!",
                    color = Color.White,
                    fontSize = 40.sp,
                    fontWeight = FontWeight.ExtraBold
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            
            Image(
                painter = painterResource(id = R.drawable.manchester_city),
                contentDescription = "man_city",
                modifier = Modifier.size(200.dp)
            )

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "Join the City family today and explore exclusive fan content, latest news, and much more.",
                color = Color.Gray,
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Main Registration Button
            HomeGradientButton("GET STARTED", logicGradient) {
                navController.navigate(ROUTE_REGISTER)
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Dual Button Row for Intent and Calculator
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                HomeGradientButton("INTENTS", mathGradient, Modifier.weight(1f)) {
                    navController.navigate(ROUTE_INTENT)
                }
                HomeGradientButton("CALCULATOR", mathGradient, Modifier.weight(1f)) {
                    navController.navigate(ROUTE_CALCULATOR)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Visit our official website",
                color = Color(0xFF2575FC),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable { /* External Link Action */ }
            )
            
            Spacer(modifier = Modifier.height(40.dp))
        }
    }
}

@Composable
fun HomeGradientButton(
    text: String, 
    gradient: Brush, 
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(64.dp)
            .background(gradient, RoundedCornerShape(20.dp)),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = onClick,
            modifier = Modifier.fillMaxSize(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
            shape = RoundedCornerShape(20.dp)
        ) {
            Text(
                text,
                fontSize = 16.sp,
                fontWeight = FontWeight.Black,
                color = Color.White
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Homepre() {
    HomeScreen(rememberNavController())
}