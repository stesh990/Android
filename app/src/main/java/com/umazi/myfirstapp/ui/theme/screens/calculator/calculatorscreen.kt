package com.umazi.myfirstapp.ui.theme.screens.calculator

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

@Composable
fun CalculatorScreen(navController: NavHostController, modifier: Modifier = Modifier) {
    var firstnum by remember { mutableStateOf(TextFieldValue("")) }
    var secondnum by remember { mutableStateOf(TextFieldValue("")) }
    var answer by remember { mutableStateOf("0") }

    // Professional Quantum Palette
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
    val accentBlue = Color(0xFF2575FC)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(mainBg)
            .verticalScroll(rememberScrollState())
    ) {
        // Top Header Section (Blended Gradient - Like Register Screen)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .background(displayGradient),
            contentAlignment = Alignment.BottomStart
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = "QUANTUM COMPUTATION",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 2.sp
                )
                Text(
                    text = answer,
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
            // Professional Styled Input Fields
            CalculatorInput(firstnum, "First Value", accentBlue) { firstnum = it }
            CalculatorInput(secondnum, "Second Value", accentBlue) { secondnum = it }

            Spacer(modifier = Modifier.height(24.dp))

            // Operation Buttons Section (Blended Gradients)
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    GradientCalcButton("+", Modifier.weight(1f), mathGradient) {
                        answer = solve(firstnum.text, secondnum.text, "+")
                    }
                    GradientCalcButton("-", Modifier.weight(1f), mathGradient) {
                        answer = solve(firstnum.text, secondnum.text, "-")
                    }
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    GradientCalcButton("×", Modifier.weight(1f), logicGradient) {
                        answer = solve(firstnum.text, secondnum.text, "*")
                    }
                    GradientCalcButton("÷", Modifier.weight(1f), logicGradient) {
                        answer = solve(firstnum.text, secondnum.text, "/")
                    }
                }
                
                // Reset Button
                Button(
                    onClick = {
                        firstnum = TextFieldValue("")
                        secondnum = TextFieldValue("")
                        answer = "0"
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEB3349))
                ) {
                    Text("PURGE DATA", fontSize = 16.sp, fontWeight = FontWeight.Black, color = Color.White)
                }
            }
        }
    }
}

@Composable
fun CalculatorInput(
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
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = accentColor,
            unfocusedBorderColor = Color.LightGray.copy(alpha = 0.5f),
            focusedLabelColor = accentColor,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White
        )
    )
}

@Composable
fun GradientCalcButton(text: String, modifier: Modifier, gradient: Brush, onClick: () -> Unit) {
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
            Text(text = text, fontSize = 34.sp, fontWeight = FontWeight.Light, color = Color.White)
        }
    }
}

fun solve(num1: String, num2: String, operation: String): String {
    val n1 = num1.toDoubleOrNull()
    val n2 = num2.toDoubleOrNull()

    if (n1 == null || n2 == null) return "???"

    val res = when (operation) {
        "+" -> n1 + n2
        "-" -> n1 - n2
        "*" -> n1 * n2
        "/" -> if (n2 != 0.0) n1 / n2 else null
        else -> null
    }
    
    return if (res == null) "Error" else {
        if (res % 1 == 0.0) res.toInt().toString() else "%.2f".format(res)
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorScreenPreview() {
    CalculatorScreen(rememberNavController())
}
