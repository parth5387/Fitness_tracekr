package com.example.fitness_tracekr

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
// import androidx.compose.ui.text.font.FontFamily // Only if we want to specify a different family
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitness_tracekr.ui.theme.Fitness_tracekrTheme

class SignUpDetailsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Fitness_tracekrTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Black
                ) {
                    SignUpDetailsScreen()
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpDetailsScreen() {
    val context = LocalContext.current
    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var selectedGender by remember { mutableStateOf("Male") } // Default to Male

    val unselectedTextColor = Color(0xFF213C53)
    val selectedHighlightColor = Color(0xFF213C53)
    val hapticFeedback = LocalHapticFeedback.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Complete Your Profile", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
        Spacer(modifier = Modifier.height(32.dp))

        // Name Field
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            placeholder = { Text("Name", fontSize = 14.sp, color = unselectedTextColor) },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                cursorColor = Color.Cyan,
                focusedContainerColor = Color(0xFF0A1928),
                unfocusedContainerColor = Color(0xFF0A1928)
            )
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Age Field
        OutlinedTextField(
            value = age,
            onValueChange = { age = it },
            placeholder = { Text("Age", fontSize = 14.sp, color = unselectedTextColor) },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                cursorColor = Color.Cyan,
                focusedContainerColor = Color(0xFF0A1928),
                unfocusedContainerColor = Color(0xFF0A1928)
            )
        )
        Spacer(modifier = Modifier.height(16.dp))

        // Gender Selection
        Text("Gender", fontSize = 16.sp, color = Color.White, modifier = Modifier.align(Alignment.Start))
        Spacer(modifier = Modifier.height(8.dp))

        val capsuleHorizontalPadding = 12.dp
        val capsuleVerticalPadding = 6.dp
        val outerContainerHeight = 48.dp 

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .height(outerContainerHeight)
                .background(color = Color(0xFF0A1928), shape = CircleShape)
                .clip(CircleShape)
        ) {
            val segmentWidth = constraints.maxWidth / 2f
            val segmentWidthDp = with(LocalDensity.current) { segmentWidth.toDp() }

            val highlightWidth = segmentWidthDp - capsuleHorizontalPadding

            val maleOffset = capsuleHorizontalPadding / 2
            val femaleOffset = segmentWidthDp + (capsuleHorizontalPadding / 2)

            val targetOffset = if (selectedGender == "Male") maleOffset else femaleOffset
            val animatedOffset by animateDpAsState(
                targetValue = targetOffset,
                animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing),
                label = "genderOffsetAnimation"
            )

            Box(
                modifier = Modifier
                    .offset(x = animatedOffset)
                    .width(highlightWidth)
                    .fillMaxHeight()
                    .padding(vertical = capsuleVerticalPadding)
                    .background(selectedHighlightColor, shape = CircleShape) 
            )

            Row(modifier = Modifier.fillMaxSize()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { 
                            if (selectedGender != "Male") {
                                selectedGender = "Male"
                                hapticFeedback.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            }
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Male",
                        color = if (selectedGender == "Male") Color.White else unselectedTextColor, 
                        fontSize = 12.sp 
                    )
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null
                        ) { 
                            if (selectedGender != "Female") {
                                selectedGender = "Female"
                                hapticFeedback.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            }
                         },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Female",
                        color = if (selectedGender == "Female") Color.White else unselectedTextColor, 
                        fontSize = 12.sp 
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(32.dp))

        // Submit Button
        Button(
            onClick = {
                if (name.isBlank() || age.isBlank()) { 
                    Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                } else {
                    val ageNum = age.toIntOrNull()
                    if (ageNum == null) {
                        Toast.makeText(context, "Please enter a valid age", Toast.LENGTH_SHORT).show()
                    } else {
                        // Navigate to WelcomeActivity (and then to ProfileGoalsActivity)
                        val intent = Intent(context, WelcomeActivity::class.java).apply {
                            // You can still pass this data if WelcomeActivity or ProfileGoalsActivity will use it.
                            // If WelcomeActivity doesn't need it, it will need to pass it on to ProfileGoalsActivity.
                            putExtra("USER_NAME", name)
                            putExtra("USER_AGE", ageNum)
                            putExtra("USER_GENDER", selectedGender)
                        }
                        context.startActivity(intent)
                        (context as? ComponentActivity)?.finish() // Finish SignUpDetailsActivity
                    }
                }
            },
            shape = CircleShape,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Cyan)
        ) {
            Text("Submit", color = Color.Black, fontWeight = FontWeight.Bold)
        }
    }
}
