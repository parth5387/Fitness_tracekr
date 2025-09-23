package com.example.fitness_tracekr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitness_tracekr.ui.theme.Fitness_tracekrTheme

class ProfileGoalsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Fitness_tracekrTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = Color.Black) {
                    MainAppScreen()
                }
            }
        }
    }
}

@Composable
fun MainAppScreen() {
    var selectedTabIndex by remember { mutableIntStateOf(0) } // 0 is Home, which is the default

    Column(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.weight(1f)) {
            when (selectedTabIndex) {
                0 -> ProfileScreenMinimalContent()
                1 -> SchedulesPage()
                2 -> StatsPage()
                3 -> FactsPage()
            }
        }

        ProfileBottomNavigationBar(
            selectedTabIndex = selectedTabIndex,
            onTabSelected = { index -> selectedTabIndex = index }
        )
    }
}

@Composable
fun ProfileScreenMinimalContent() {
    val bannerHeight = 120.dp
    val totalAvatarDiameter = 80.dp
    val borderThickness = 5.dp
    val blockColor1 = Color(0xFF0A1928)
    val blockColor2 = Color(0xFF131218)
    val cornerRadius = 12.dp
    val bannerColor = Color(0xFF6200EE)
    val topShadowHeight = 32.dp

    val horizontalPadding = 16.dp
    val spacingBelowAvatar = 24.dp
    val spacingBetweenBlocks = 16.dp
    val bottomScreenPadding = 16.dp

    Column(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier.fillMaxWidth().height(bannerHeight)
            ) {
                Box(modifier = Modifier.matchParentSize().background(bannerColor))
                Box(
                    modifier = Modifier.fillMaxWidth().height(topShadowHeight)
                        .background(brush = Brush.verticalGradient(colors = listOf(Color.Black.copy(alpha = 0.8f), Color.Transparent)))
                        .align(Alignment.TopStart)
                )
            }
            Column(
                modifier = Modifier.padding(top = bannerHeight - (totalAvatarDiameter / 2) - 10.dp).padding(start = horizontalPadding),
                horizontalAlignment = Alignment.Start
            ) {
                Box(
                    modifier = Modifier.size(totalAvatarDiameter).background(Color.Black, shape = CircleShape).padding(borderThickness)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.black_stickman_cyanbg),
                        contentDescription = "User Avatar",
                        modifier = Modifier.fillMaxSize().clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
        Column(
            modifier = Modifier.weight(1f).fillMaxWidth()
                .padding(horizontal = horizontalPadding).padding(top = spacingBelowAvatar).padding(bottom = bottomScreenPadding),
            verticalArrangement = Arrangement.spacedBy(spacingBetweenBlocks)
        ) {
            Box(modifier = Modifier.fillMaxWidth().weight(1f).background(blockColor1, RoundedCornerShape(cornerRadius)))
            Box(modifier = Modifier.fillMaxWidth().weight(1f).background(blockColor2, RoundedCornerShape(cornerRadius)))
        }
    }
}

@Composable
fun SchedulesPage() {
    Box(modifier = Modifier.fillMaxSize().background(Color.Black), contentAlignment = Alignment.Center) {
        Text(text = "Schedules", style = TextStyle(color = Color.White, fontSize = 24.sp))
    }
}

@Composable
fun StatsPage() {
    Box(modifier = Modifier.fillMaxSize().background(Color.Black), contentAlignment = Alignment.Center) {
        Text(text = "Stats", style = TextStyle(color = Color.White, fontSize = 24.sp))
    }
}

@Composable
fun FactsPage() {
    Box(modifier = Modifier.fillMaxSize().background(Color.Black), contentAlignment = Alignment.Center) {
        Text(text = "Facts", style = TextStyle(color = Color.White, fontSize = 24.sp))
    }
}

@Composable
fun ProfileBottomNavigationBar(selectedTabIndex: Int, onTabSelected: (Int) -> Unit) {
    val navItems = listOf(
        "Home" to Icons.Default.Home,
        "Schedules" to Icons.Default.DateRange,
        "Stats" to Icons.Default.BarChart,
        "Facts" to Icons.Default.MenuBook
    )

    val navBarWidth = 320.dp
    val itemWidth = navBarWidth / navItems.size
    val pillHeight = 40.dp
    val pillWidth = 60.dp

    val pillOffset by animateDpAsState(
        targetValue = (itemWidth * selectedTabIndex) + (itemWidth / 2) - (pillWidth / 2),
        label = "animation 1"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 8.dp)
            .height(60.dp),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .width(navBarWidth)
                .fillMaxHeight()
                .background(Color(0xFF0A1928), RoundedCornerShape(30.dp)),
            contentAlignment = Alignment.CenterStart
        ) {
            // The animated cyan pill
            Box(
                modifier = Modifier
                    .offset(x = pillOffset)
                    .size(width = pillWidth, height = pillHeight)
                    .background(Color.Cyan, RoundedCornerShape(20.dp))
            )

            // The icons on top
            Row(
                modifier = Modifier.fillMaxSize(),
                horizontalArrangement = Arrangement.SpaceAround,
                verticalAlignment = Alignment.CenterVertically
            ) {
                navItems.forEachIndexed { index, (label, icon) ->
                    val isSelected = selectedTabIndex == index
                    ProfileNavigationIcon(
                        icon = icon,
                        label = label,
                        isSelected = isSelected,
                        onClick = { onTabSelected(index) }
                    )
                }
            }
        }
    }
}

@Composable
fun ProfileNavigationIcon(
    icon: ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    val iconColor = if (isSelected) Color.Black else Color.White

    Box(
        modifier = Modifier
            .fillMaxHeight()
            .width(60.dp) // Fixed width for each icon area
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = iconColor,
            modifier = Modifier.size(28.dp)
        )
    }
}
