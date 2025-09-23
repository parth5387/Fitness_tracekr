package com.example.fitness_tracekr

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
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
            Box(modifier = Modifier.fillMaxWidth().weight(1f).background(blockColor1, RoundedCornerShape(cornerRadius))) {
                DailyActivitySummary()
            }
            Box(modifier = Modifier.fillMaxWidth().weight(1f).background(blockColor2, RoundedCornerShape(cornerRadius))) {
                WorkoutSummaryBlock()
            }
        }
    }
}

data class ActivityData(val name: String, val currentValue: Float, val goal: Float, val color: Color)

@Composable
fun DailyActivitySummary(modifier: Modifier = Modifier) {
    val activities = remember {
        listOf(
            ActivityData("Steps", 6540f, 10000f, Color(0xff4c7fe8)),
            ActivityData("Water", 6f, 8f, Color(0xff4ce8de)),
            ActivityData("Sleep", 7.5f, 8f, Color(0xff874ce8))
        )
    }

    val animatedSteps by animateFloatAsState(targetValue = activities[0].currentValue / activities[0].goal, label = "steps_progress")
    val animatedWater by animateFloatAsState(targetValue = activities[1].currentValue / activities[1].goal, label = "water_progress")
    val animatedSleep by animateFloatAsState(targetValue = activities[2].currentValue / activities[2].goal, label = "sleep_progress")
    val animatedProgresses = listOf(animatedSteps, animatedWater, animatedSleep)

    Column(modifier = modifier.padding(16.dp).fillMaxSize()) {
        Text(
            text = "Daily Activity",
            style = TextStyle(color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        )
        Spacer(Modifier.height(16.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(modifier = Modifier.size(150.dp).weight(1f), contentAlignment = Alignment.Center) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val canvasSize = size.minDimension
                    val strokeWidth = 25f
                    val spacing = 15f

                    animatedProgresses.forEachIndexed { index, progress ->
                        val radius = (canvasSize / 2) - (strokeWidth / 2) - (index * (strokeWidth + spacing))

                        // Background ring
                        drawCircle(
                            color = activities[index].color.copy(alpha = 0.2f),
                            radius = radius,
                            style = Stroke(width = strokeWidth)
                        )
                        // Progress ring
                        drawArc(
                            color = activities[index].color,
                            startAngle = -90f,
                            sweepAngle = 360 * progress,
                            useCenter = false,
                            topLeft = Offset((size.width - 2 * radius) / 2, (size.height - 2 * radius) / 2),
                            size = Size(radius * 2, radius * 2),
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )
                    }
                }
            }

            Spacer(Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                activities.forEach {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(modifier = Modifier.size(10.dp).background(it.color, CircleShape))
                        Spacer(Modifier.width(8.dp))
                        Column {
                            Text(text = it.name, color = Color.White, fontSize = 16.sp)
                            Text(
                                text = "${it.currentValue.toInt()} / ${it.goal.toInt()}",
                                color = Color.White.copy(alpha = 0.8f),
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

data class Workout(val name: String, val date: String)

@Composable
fun WorkoutSummaryBlock(modifier: Modifier = Modifier) {
    val recentWorkouts = remember {
        listOf(
            Workout("Full Body Strength", "Yesterday"),
            Workout("Morning Run", "3 days ago"),
            Workout("Yoga Session", "Last week")
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Recent Workouts",
            style = TextStyle(color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        )
        Spacer(Modifier.height(16.dp))
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            recentWorkouts.forEach { workout ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.FitnessCenter,
                        contentDescription = null,
                        tint = Color.Cyan,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(text = workout.name, color = Color.White, fontSize = 16.sp)
                        Text(text = workout.date, color = Color.White.copy(alpha = 0.7f), fontSize = 14.sp)
                    }
                }
            }
        }
    }
}

data class Task(val id: Int, val description: String, val isCompleted: Boolean)

@Composable
fun SchedulesPage() {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { TasksBlock() }
        item { GoalsBlock() }
        item { RemindersBlock() }
    }
}

@Composable
fun TasksBlock() {
    val initialTasks = remember {
        listOf(
            Task(1, "Morning Run - 5km", false),
            Task(2, "Full Body Workout", false),
            Task(3, "Meal Prep for the week", true),
        )
    }
    var tasks by remember { mutableStateOf(initialTasks) }
    var newTaskDescription by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF0A1928), RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Text(
            text = "Tasks",
            style = TextStyle(color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            tasks.forEach { task ->
                TaskItem(task = task, onCheckedChange = { isChecked ->
                    tasks = tasks.map { if (it.id == task.id) it.copy(isCompleted = isChecked) else it }
                })
            }
        }

        Spacer(Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = newTaskDescription,
                onValueChange = { newTaskDescription = it },
                placeholder = { Text("Add a new task...") },
                modifier = Modifier.weight(1f),
                colors = OutlinedTextFieldDefaults.colors(
                    unfocusedContainerColor = Color.Transparent,
                    focusedContainerColor = Color.Transparent,
                    cursorColor = Color.Cyan,
                    focusedLabelColor = Color.Cyan,
                    unfocusedLabelColor = Color.Gray,
                    focusedBorderColor = Color.Cyan,
                    unfocusedBorderColor = Color.Gray,
                ),
                textStyle = TextStyle(color = Color.White)
            )
            Button(
                onClick = {
                    if (newTaskDescription.isNotBlank()) {
                        val newId = (tasks.maxOfOrNull { it.id } ?: 0) + 1
                        tasks = tasks + Task(newId, newTaskDescription, false)
                        newTaskDescription = ""
                    }
                },
                shape = CircleShape,
                modifier = Modifier.size(48.dp),
                contentPadding = PaddingValues(0.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Cyan)
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add task",
                    tint = Color.Black
                )
            }
        }
    }
}

data class Goal(val name: String, val currentValue: Float, val goal: Float, val color: Color)

@Composable
fun GoalsBlock() {
    val goals = remember {
        listOf(
            Goal("Complete 30 workouts", 15f, 30f, Color.Cyan),
            Goal("Read 5 books", 2f, 5f, Color(0xff4c7fe8)),
            Goal("Run 100 km", 42f, 100f, Color(0xff874ce8))
        )
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF0A1928), RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Text(
            text = "Goals",
            style = TextStyle(color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(bottom = 16.dp)
        )
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            goals.forEach { goal ->
                GoalItem(goal = goal)
            }
        }
    }
}

@Composable
fun GoalItem(goal: Goal) {
    val animatedProgress by animateFloatAsState(targetValue = goal.currentValue / goal.goal, label = "")

    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = goal.name, color = Color.White, fontSize = 16.sp)
            Text(
                text = "${goal.currentValue.toInt()}/${goal.goal.toInt()}",
                color = Color.White.copy(alpha = 0.7f),
                fontSize = 14.sp
            )
        }
        Spacer(Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { animatedProgress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = goal.color,
            trackColor = goal.color.copy(alpha = 0.2f)
        )
    }
}


@Composable
fun RemindersBlock() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF0A1928), RoundedCornerShape(12.dp))
            .padding(16.dp)
    ) {
        Text(
            text = "Reminders",
            style = TextStyle(color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(bottom = 8.dp)
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp),
            contentAlignment = Alignment.Center
        ) {
            Text("Reminders coming soon", style = TextStyle(color = Color.White, fontSize = 20.sp))
        }
    }
}

@Composable
fun TaskItem(task: Task, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!task.isCompleted) }
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = task.isCompleted,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(checkedColor = Color.Cyan, checkmarkColor = Color.Black, uncheckedColor = Color.Gray)
        )
        Spacer(Modifier.width(8.dp))
        Text(text = task.description, modifier = Modifier.weight(1f), style = TextStyle(color = if (task.isCompleted) Color.Gray else Color.White))
    }
}

@Composable
fun StatsPage() {
    val weeklySteps = remember {
        listOf(
            "Mon" to 6540,
            "Tue" to 8200,
            "Wed" to 4500,
            "Thu" to 9800,
            "Fri" to 7300,
            "Sat" to 12000,
            "Sun" to 5800
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Weekly Activity",
            style = TextStyle(color = Color.White, fontSize = 28.sp, fontWeight = FontWeight.Bold),
            modifier = Modifier.padding(bottom = 24.dp).align(Alignment.Start)
        )

        WeeklyActivityChart(weeklySteps = weeklySteps)
    }
}

@Composable
fun WeeklyActivityChart(weeklySteps: List<Pair<String, Int>>) {
    val maxSteps = weeklySteps.maxOfOrNull { it.second } ?: 1

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
            .background(Color(0xFF0A1928), RoundedCornerShape(12.dp))
            .padding(16.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Bottom
        ) {
            weeklySteps.forEach { (day, steps) ->
                Bar(
                    day = day,
                    value = steps,
                    maxValue = maxSteps
                )
            }
        }
    }
}

@Composable
fun Bar(day: String, value: Int, maxValue: Int) {
    val barHeightFraction by animateFloatAsState(targetValue = value.toFloat() / maxValue, label = "${day}_bar_height")

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom,
        modifier = Modifier.fillMaxHeight()
    ) {
        Text(text = value.toString(), color = Color.White.copy(0.7f), fontSize = 12.sp)
        Spacer(Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .width(35.dp)
                .fillMaxHeight(fraction = barHeightFraction)
                .clip(RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp))
                .background(Color.Cyan)
        )
        Spacer(Modifier.height(8.dp))
        Text(text = day, color = Color.White, fontWeight = FontWeight.Bold)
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
