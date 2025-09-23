package com.example.fitness_tracekr

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.fitness_tracekr.ui.theme.Fitness_tracekrTheme
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.util.Locale

class LoginActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        setContent {
            Fitness_tracekrTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Black
                ) {
                    LoginScreen()
                }
            }
        }
    }
}

// Helper function for title casing
fun String.toTitleCase(): String {
    return this.split(' ').joinToString(" ") {
        it.replaceFirstChar { char ->
            if (char.isLowerCase()) char.titlecase(Locale.getDefault()) else char.toString()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen() {
    val context = LocalContext.current
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by rememberSaveable { mutableStateOf(false) }

    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var isEmailError by remember { mutableStateOf(false) } 
    var isPasswordError by remember { mutableStateOf(false) }

    var showErrorInEmailField by remember { mutableStateOf(false) }
    var showErrorInPasswordField by remember { mutableStateOf(false) }

    val scope = rememberCoroutineScope()
    val hapticFeedback = LocalHapticFeedback.current
    val emailShakeOffset = remember { Animatable(0f) }
    val passwordShakeOffset = remember { Animatable(0f) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(Color.White)
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_launcher),
                contentDescription = stringResource(id = R.string.login_app_logo_content_description),
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        OutlinedTextField(
            value = if (showErrorInEmailField) emailError ?: "" else email,
            onValueChange = {
                if (showErrorInEmailField) {
                    showErrorInEmailField = false 
                }
                email = it
                isEmailError = false 
            },
            readOnly = showErrorInEmailField,
            placeholder = if (showErrorInEmailField) null else {
                {
                    Text(
                        stringResource(id = R.string.login_email_label),
                        fontSize = 14.sp,
                        color = Color(0xFF213C53)
                    )
                }
            },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .offset(x = emailShakeOffset.value.dp),
            singleLine = true,
            textStyle = if (showErrorInEmailField) {
                LocalTextStyle.current.copy(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Normal, fontSize = 12.sp)
            } else {
                LocalTextStyle.current.copy(fontFamily = FontFamily.Default, fontWeight = FontWeight.Normal)
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = if (showErrorInEmailField) Color.Cyan else Color.White,
                unfocusedTextColor = if (showErrorInEmailField) Color.Cyan else Color.White,
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                errorBorderColor = Color.Transparent,
                cursorColor = Color.Cyan,
                focusedContainerColor = Color(0xFF0A1928),
                unfocusedContainerColor = Color(0xFF0A1928),
                disabledContainerColor = Color(0xFF0A1928),
                errorContainerColor = Color(0xFF0A1928)
            ),
            trailingIcon = if (showErrorInEmailField) null else {
                {
                    Icon(
                        imageVector = Icons.Default.Email,
                        contentDescription = "Email Icon",
                        tint = Color(0xFF213C53),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = if (showErrorInPasswordField) passwordError ?: "" else password,
            onValueChange = {
                if (showErrorInPasswordField) {
                    showErrorInPasswordField = false 
                }
                password = it
                isPasswordError = false 
            },
            readOnly = showErrorInPasswordField,
            placeholder = if (showErrorInPasswordField) null else {
                {
                    Text(
                        stringResource(id = R.string.login_password_label),
                        fontSize = 14.sp,
                        color = Color(0xFF213C53)
                    )
                }
            },
            visualTransformation = if (showErrorInPasswordField) VisualTransformation.None else if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .offset(x = passwordShakeOffset.value.dp),
            singleLine = true,
            textStyle = if (showErrorInPasswordField) {
                LocalTextStyle.current.copy(fontFamily = FontFamily.Serif, fontWeight = FontWeight.Normal, fontSize = 12.sp)
            } else {
                LocalTextStyle.current.copy(fontFamily = FontFamily.Default, fontWeight = FontWeight.Normal)
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = if (showErrorInPasswordField) Color.Cyan else Color.White,
                unfocusedTextColor = if (showErrorInPasswordField) Color.Cyan else Color.White,
                focusedBorderColor = Color.Transparent,
                unfocusedBorderColor = Color.Transparent,
                errorBorderColor = Color.Transparent,
                cursorColor = Color.Cyan,
                focusedContainerColor = Color(0xFF0A1928),
                unfocusedContainerColor = Color(0xFF0A1928),
                disabledContainerColor = Color(0xFF0A1928),
                errorContainerColor = Color(0xFF0A1928)
            ),
            trailingIcon = if (showErrorInPasswordField) null else {
                {
                    val image = if (passwordVisible) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                    val description = if (passwordVisible) "Hide password" else "Show password"
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = image,
                            contentDescription = description,
                            tint = Color(0xFF213C53),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        )

        Box(modifier = Modifier.fillMaxWidth()) {
            TextButton(
                onClick = { /* TODO: Implement Forgot Password */ },
                modifier = Modifier.align(Alignment.CenterEnd)
            ) {
                Text(stringResource(id = R.string.login_forgot_password), color = Color.LightGray)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                isEmailError = false
                emailError = null
                showErrorInEmailField = false 
                isPasswordError = false
                passwordError = null
                showErrorInPasswordField = false 

                var emailIsValid = true
                if (email.isBlank()) {
                    emailError = "Email cannot be empty.".toTitleCase()
                    isEmailError = true
                    emailIsValid = false
                } else if (email.length > 30) {
                    emailError = "Email cannot exceed 30 characters.".toTitleCase()
                    isEmailError = true
                    emailIsValid = false
                } else if (!email.contains("@")) {
                    emailError = "Invalid email format (missing '@').".toTitleCase()
                    isEmailError = true
                    emailIsValid = false
                } else {
                    val parts = email.split("@")
                    if (parts.size != 2 || parts[0].isBlank() || parts[1].isBlank()) {
                        emailError = "Invalid email format (local or domain part is empty).".toTitleCase()
                        isEmailError = true
                        emailIsValid = false
                    } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches() || email.contains(" ")) {
                        emailError = "Invalid email format or contains spaces.".toTitleCase()
                        isEmailError = true
                        emailIsValid = false
                    }
                }

                if (!emailIsValid) {
                    hapticFeedback.performHapticFeedback(HapticFeedbackType.LongPress)
                    scope.launch {
                        emailShakeOffset.animateTo(targetValue = 7f, animationSpec = tween(50))
                        emailShakeOffset.animateTo(targetValue = -7f, animationSpec = tween(50))
                        emailShakeOffset.animateTo(targetValue = 7f, animationSpec = tween(50))
                        emailShakeOffset.animateTo(targetValue = 0f, animationSpec = tween(50))
                    }
                    showErrorInEmailField = true
                    scope.launch { delay(2500L); showErrorInEmailField = false }
                    return@Button
                }

                var passwordIsValid = true
                if (password.isBlank()) {
                    passwordError = "Password cannot be empty.".toTitleCase()
                    isPasswordError = true
                    passwordIsValid = false
                } else if (password.length < 4) {
                    passwordError = "Password must be at least 4 characters.".toTitleCase()
                    isPasswordError = true
                    passwordIsValid = false
                } else if (password.length > 8) {
                    passwordError = "Password cannot exceed 8 characters.".toTitleCase()
                    isPasswordError = true
                    passwordIsValid = false
                }

                if (!passwordIsValid) {
                    hapticFeedback.performHapticFeedback(HapticFeedbackType.LongPress)
                    scope.launch {
                        passwordShakeOffset.animateTo(targetValue = 7f, animationSpec = tween(50))
                        passwordShakeOffset.animateTo(targetValue = -7f, animationSpec = tween(50))
                        passwordShakeOffset.animateTo(targetValue = 7f, animationSpec = tween(50))
                        passwordShakeOffset.animateTo(targetValue = 0f, animationSpec = tween(50))
                    }
                    showErrorInPasswordField = true
                    scope.launch { delay(2500L); showErrorInPasswordField = false }
                    return@Button
                }
                
                Toast.makeText(context, context.getString(R.string.login_login_toast), Toast.LENGTH_SHORT).show()
                val intent = Intent(context, MainActivity::class.java)
                context.startActivity(intent)
                (context as? ComponentActivity)?.finish()
            },
            shape = CircleShape,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Cyan)
        ) {
            Text(stringResource(id = R.string.login_login_button), color = Color.Black, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
            onClick = { 
                val intent = Intent(context, SignUpDetailsActivity::class.java)
                context.startActivity(intent)
                (context as? ComponentActivity)?.finish() // Added finish here
            },
            shape = CircleShape,
            modifier = Modifier.fillMaxWidth(),
            border = BorderStroke(1.dp, Color.Cyan),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.Cyan)
        ) {
            Text(stringResource(id = R.string.login_signup_button), fontWeight = FontWeight.Bold)
        }
    }
}
