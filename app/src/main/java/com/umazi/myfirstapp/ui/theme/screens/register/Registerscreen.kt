package com.umazi.myfirstapp.ui.theme.screens.register

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.umazi.myfirstapp.navigation.ROUTE_LOGIN
import com.umazi.myfirstapp.navigation.ROUTE_DASHBOARD

@Composable
fun RegisterScreen(navController: NavHostController) {
    var fullname by remember { mutableStateOf(TextFieldValue()) }
    var email by remember { mutableStateOf(TextFieldValue()) }
    var address by remember { mutableStateOf(TextFieldValue()) }
    var password by remember { mutableStateOf(TextFieldValue()) }
    var confirmpass by remember { mutableStateOf(TextFieldValue()) }

    // Professional Quantum Palette
    val mainBg = Color(0xFFF8F9FD)
    val displayGradient = Brush.linearGradient(
        colors = listOf(Color(0xFF6A11CB), Color(0xFF2575FC))
    )
    val logicGradient = Brush.linearGradient(
        colors = listOf(Color(0xFF4776E6), Color(0xFF8E54E9))
    )
    val accentBlue = Color(0xFF2575FC)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(mainBg)
            .verticalScroll(rememberScrollState())
    ) {
        // Top Header Section (Blended Gradient)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .background(displayGradient),
            contentAlignment = Alignment.BottomStart
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = "QUANTUM ACCESS",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
                Text(
                    text = "Create Account",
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
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Professional Styled Input Fields
            RegisterInput(fullname, "Full Name", accentBlue) { fullname = it }
            RegisterInput(email, "Email Address", accentBlue) { email = it }
            RegisterInput(address, "Physical Address", accentBlue) { address = it }
            RegisterInput(password, "Password", accentBlue) { password = it }
            RegisterInput(confirmpass, "Confirm Password", accentBlue) { confirmpass = it }

            Spacer(modifier = Modifier.height(24.dp))

            // Main Action Button (Blended Gradient)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .background(logicGradient, RoundedCornerShape(20.dp)),
                contentAlignment = Alignment.Center
            ) {
                Button(
                    onClick = { navController.navigate(ROUTE_DASHBOARD) },
                    modifier = Modifier.fillMaxSize(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    shape = RoundedCornerShape(20.dp)
                ) {
                    Text(
                        "INITIALIZE REGISTRATION",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Black,
                        color = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                "Already a member? Sign in here",
                modifier = Modifier.clickable {
                    navController.navigate(ROUTE_LOGIN)
                },
                color = Color(0xFF4776E6),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun RegisterInput(
    value: TextFieldValue,
    label: String,
    accentColor: Color,
    onValueChange: (TextFieldValue) -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label, fontWeight = FontWeight.Medium) },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = accentColor,
            unfocusedBorderColor = Color.LightGray.copy(alpha = 0.5f),
            focusedLabelColor = accentColor,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White
        )
    )
}

@Preview(showBackground = true)
@Composable
private fun Registerpre() {
    RegisterScreen(rememberNavController())
}
