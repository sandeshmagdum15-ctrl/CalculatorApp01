package com.example.calculatorapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CalculatorUI(modifier: Modifier = Modifier) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Calculator",
                        fontWeight = FontWeight.SemiBold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Menu"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Default.History,
                            contentDescription = "Search"
                        )
                    }
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Default.MoreVert,
                            contentDescription = "More"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Blue,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->

        var text1 by remember { mutableStateOf("") }
        var text2 by remember { mutableStateOf("") }

        // 2. Simple calculation function
        fun calculate(input: String): String {
            try {
                val parts = input.trim().split(" ")
                if (parts.isEmpty()) return ""
                var total = parts[0].toDouble()
                var i = 1
                while (i < parts.size - 1) {
                    val op = parts[i]
                    val nextNum = parts[i + 1].toDouble()
                    when (op) {
                        "+" -> total += nextNum
                        "-" -> total -= nextNum
                        "*" -> total *= nextNum
                        "/" -> total /= nextNum
                    }
                    i += 2
                }

                return if (total % 1 == 0.0) total.toLong().toString() else total.toString()
            } catch (e: Exception) {
                return "Error"
            }
        }

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(3.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom
        ) {

            OutlinedTextField(
                value = text1,
                onValueChange = { text1 = it },
                label = { Text("Enter The Number",
                    color = Color.Black) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedTextField(
                value = text2,
                onValueChange = { text2 = it },
                label = { Text("Result",
                    color = Color.Black) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            Row() {
                Button(
                    onClick = { text1 += "7" },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(80.dp).width(95.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray.copy(.9f),
                        contentColor = Color.White)
                ) { Text("7", fontSize = 20.sp) }
                Spacer(modifier = Modifier.width(2.dp))

                Button(
                    onClick = { text1 += "8" },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(80.dp).width(95.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray.copy(.9f),
                        contentColor = Color.White)
                ) { Text("8", fontSize = 20.sp) }
                Spacer(modifier = Modifier.width(2.dp))

                Button(
                    onClick = { text1 += "9" },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(80.dp).width(95.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray.copy(.9f),
                        contentColor = Color.White)
                ) { Text("9", fontSize = 20.sp) }
                Spacer(modifier = Modifier.width(2.dp))

                Button(
                    onClick = { text1 += " * " },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(80.dp).width(95.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray.copy(.9f),
                        contentColor = Color.White)
                ) { Text("*", fontSize = 20.sp) }
            }

            Spacer(modifier = Modifier.height(1.5.dp))

            Row() {
                Button(
                    onClick = { text1 += "4" },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(80.dp).width(95.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray.copy(.9f),
                        contentColor = Color.White)
                ) { Text("4", fontSize = 20.sp) }
                Spacer(modifier = Modifier.width(2.dp))

                Button(
                    onClick = { text1 += "5" },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(80.dp).width(95.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray.copy(.9f),
                        contentColor = Color.White)
                ) { Text("5", fontSize = 20.sp) }
                Spacer(modifier = Modifier.width(2.dp))

                Button(
                    onClick = { text1 += "6" },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(80.dp).width(95.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray.copy(.9f),
                        contentColor = Color.White)
                ) { Text("6", fontSize = 20.sp) }
                Spacer(modifier = Modifier.width(2.dp))

                Button(
                    onClick = { text1 += " - " },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(80.dp).width(95.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray.copy(.9f),
                        contentColor = Color.White)
                ) { Text("-", fontSize = 20.sp) }
            }

            Spacer(modifier = Modifier.height(1.5.dp))

            Row() {
                Button(
                    onClick = { text1 += "1" },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(80.dp).width(95.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray.copy(.9f),
                        contentColor = Color.White)
                ) { Text("1", fontSize = 20.sp) }
                Spacer(modifier = Modifier.width(2.dp))

                Button(
                    onClick = { text1 += "2" },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(80.dp).width(95.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray.copy(.9f),
                        contentColor = Color.White)
                ) { Text("2", fontSize = 20.sp) }
                Spacer(modifier = Modifier.width(2.dp))

                Button(
                    onClick = { text1 += "3" },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(80.dp).width(95.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray.copy(.9f),
                        contentColor = Color.White)
                ) { Text("3", fontSize = 20.sp) }
                Spacer(modifier = Modifier.width(2.dp))

                Button(
                    onClick = { text1 += " + " },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(80.dp).width(95.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray.copy(.9f),
                        contentColor = Color.White)
                ) { Text("+", fontSize = 20.sp) }
            }

            Spacer(modifier = Modifier.height(1.5.dp))

            Row() {
                Button(
                    onClick = {
                        text1 = ""
                        text2 = ""
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(80.dp).width(95.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Black.copy(.9f),
                        contentColor = Color.White)
                ) {
                    Text("AC", fontSize = 18.sp)
                }
                Spacer(modifier = Modifier.width(2.dp))

                Button(
                    onClick = { text1 += "0" },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(80.dp).width(95.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray.copy(.9f),
                        contentColor = Color.White)

                ) { Text("0", fontSize = 20.sp) }
                Spacer(modifier = Modifier.width(2.dp))

                Button(
                    onClick = { text1 += " / " },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(80.dp).width(95.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.DarkGray.copy(.9f),
                        contentColor = Color.White
                    )
                ) { Text("/", fontSize = 20.sp) }
                Spacer(modifier = Modifier.width(2.dp))

                Button(
                    onClick = { text2 = calculate(text1) },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.height(80.dp).width(95.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.Blue.copy(.9f),
                        contentColor = Color.White
                    )
                ) {
                    Text("=", fontSize = 20.sp)
                }
            }
        }
    }
}
