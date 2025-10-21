package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { RegistrationScreen() }
    }
}

@Composable
fun RegistrationScreen() {
    // Color constants
    val purple = Color(0xFF7B61FF)
    val backgroundGray = Color(0xFFEDE8FF)
    val borderGray = Color(0xFF6E6A76)
    val textGray = Color(0xFF3D3842)
    
    var name by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }
    val classes = listOf("X", "F", "A", "AA")
    var selected by remember { mutableStateOf(classes.first()) }

    Surface(color = backgroundGray) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .border(6.dp, borderGray, RoundedCornerShape(8.dp))
                .padding(24.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(id = R.string.registration_title),
                    color = purple,
                    fontSize = 40.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                Spacer(Modifier.height(24.dp))
                Text(
                    text = stringResource(id = R.string.registration_subtitle),
                    color = borderGray,
                    fontSize = 20.sp,
                    lineHeight = 24.sp
                )
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    placeholder = { Text("---") },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = purple,
                        unfocusedBorderColor = purple,
                        focusedTextColor = textGray,
                        unfocusedTextColor = textGray,
                        cursorColor = purple
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                )
                Spacer(Modifier.height(24.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .border(6.dp, purple)
                    ) { /* left icon placeholder */ }
                    Spacer(Modifier.width(16.dp))
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .border(6.dp, purple)
                    ) { /* right icon placeholder */ }
                    Spacer(Modifier.width(16.dp))
                    Box {
                        Column(
                            modifier = Modifier
                                .width(140.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .height(40.dp)
                                    .fillMaxWidth()
                                    .border(6.dp, purple)
                                    .clickable { expanded = !expanded }
                                    .padding(horizontal = 8.dp),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                Text(selected)
                            }
                            if (expanded) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .border(6.dp, purple)
                                        .background(Color.Transparent)
                                ) {
                                    classes.forEach { item ->
                                        Text(
                                            text = item,
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable {
                                                    selected = item
                                                    expanded = false
                                                }
                                                .padding(8.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
