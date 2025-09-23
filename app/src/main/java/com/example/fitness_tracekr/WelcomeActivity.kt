package com.example.fitness_tracekr

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.filled.ArrowForward 
import androidx.compose.material.icons.filled.MenuBook // Ensure this is available, usually covered by filled.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.* 
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush 
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer 
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight 
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitness_tracekr.ui.theme.Fitness_tracekrTheme

class WelcomeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val userName = intent.getStringExtra("USER_NAME")
        setContent {
            Fitness_tracekrTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color.Transparent 
                ) {
                    WelcomeScreen(userName = userName)
                }
            }
        }
    }
}

@Composable
fun WelcomeScreen(userName: String?) {
    val context = LocalContext.current

    val featureItems = listOf(
        Pair(Icons.Filled.DirectionsWalk, "Track your steps"),
        Pair(Icons.Filled.CheckCircle, "Smash your goals"),
        Pair(Icons.Filled.FitnessCenter, "Plan your workouts"),
        Pair(Icons.Filled.Bedtime, "Improve your sleep"),
        Pair(Icons.Filled.LocalDrink, "Stay hydrated"),
        Pair(Icons.Filled.MenuBook, "Get daily motivation") // Changed icon to MenuBook
    )

    val colorIcon2 = Color(0xFFe51376)
    val colorIcon3 = Color(0xFFff9900)
    val colorIcon4 = Color(0xFF00e980)
    val colorIcon5 = Color(0xFFfd77d7)
    val colorIcon6 = Color(0xFFeedaea)
    val customIconTints = listOf(colorIcon2, colorIcon3, colorIcon4, colorIcon5, colorIcon6)

    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        visible = true
    }
    val alpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(durationMillis = 1200), 
        label = "alphaAnimation"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF202020), Color.Black) 
                )
            )
            .padding(horizontal = 32.dp, vertical = 48.dp), 
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.graphicsLayer(alpha = alpha), 
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp) 
        ) {
            Text(
                text = "Welcome, ${userName ?: "User"}!",
                style = TextStyle(
                    color = Color.White, 
                    fontSize = 28.sp, 
                    textAlign = TextAlign.Center,
                    fontWeight = FontWeight.Bold 
                )
            )
            Text(
                text = "Welcome to FitTrack!",
                style = TextStyle(color = Color.White, fontSize = 20.sp, textAlign = TextAlign.Center)
            )
            Text(
                text = "Your all-in-one fitness companion.",
                style = TextStyle(color = Color.Gray, fontSize = 16.sp, textAlign = TextAlign.Center)
            )

            Spacer(modifier = Modifier.height(16.dp)) 

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.Start 
            ) {
                featureItems.forEachIndexed { index, (icon, text) ->
                    val tintForThisIcon = if (index == 0) {
                        Color.Cyan
                    } else {
                        customIconTints.getOrElse(index - 1) { Color.Cyan } 
                    }
                    FeatureRow(icon = icon, text = text, iconTint = tintForThisIcon)
                }
            }

            Spacer(modifier = Modifier.height(16.dp)) 

            Text(
                text = "Let’s begin your journey to a healthier, stronger, and happier you!",
                style = TextStyle(color = Color.White, fontSize = 16.sp, textAlign = TextAlign.Center)
            )

            Spacer(modifier = Modifier.height(24.dp)) 

            Button(
                onClick = {
                    val intent = Intent(context, ProfileGoalsActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    context.startActivity(intent)
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Cyan),
                modifier = Modifier.fillMaxWidth(0.8f) 
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp) 
                ) {
                    Text("Let's Begin", style = TextStyle(color = Color.Black, fontSize = 18.sp))
                    Icon(
                        imageVector = Icons.Filled.ArrowForward,
                        contentDescription = null, 
                        tint = Color.Black 
                    )
                }
            }
        }
    }
}

@Composable
fun FeatureRow(icon: ImageVector, text: String, iconTint: Color) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.Start) 
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null, 
            tint = iconTint, 
            modifier = Modifier.size(24.dp)
        )
        Text(
            text = text,
            style = TextStyle(color = Color.White, fontSize = 16.sp)
        )
    }
}
