package ai.anis.globaljobs

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val BrandRed = Color(0xFFD62828)
private val Navy = Color(0xFF17243A)
private val Page = Color(0xFFF6F7FB)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AnisApp() }
    }
}

@Composable
fun AnisApp() {
    var selected by remember { mutableStateOf("Home") }
    var search by remember { mutableStateOf("") }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = BrandRed,
            secondary = Navy,
            background = Page,
            surface = Color.White
        )
    ) {
        Scaffold(
            containerColor = Page,
            bottomBar = {
                NavigationBar(containerColor = Color.White) {
                    val items = listOf(
                        "Home" to Icons.Default.Home,
                        "Jobs" to Icons.Default.Work,
                        "CV" to Icons.Default.Description,
                        "Coach" to Icons.Default.Psychology,
                        "Profile" to Icons.Default.Person
                    )
                    items.forEach { (label, icon) ->
                        NavigationBarItem(
                            selected = selected == label,
                            onClick = { selected = label },
                            icon = { Icon(icon, contentDescription = label) },
                            label = { Text(label) }
                        )
                    }
                }
            }
        ) { padding ->
            when (selected) {
                "Home" -> HomeScreen(
                    search = search,
                    onSearch = { search = it },
                    onOpen = { selected = it },
                    modifier = Modifier.padding(padding)
                )
                "Jobs" -> SimpleScreen(
                    title = "Global Job Search",
                    description = "Search real opportunities from connected job sources. Listings will appear here after verified job-source integrations are configured.",
                    modifier = Modifier.padding(padding)
                )
                "CV" -> SimpleScreen(
                    title = "AI CV Builder",
                    description = "Create an ATS-friendly CV, improve your existing resume and prepare a tailored cover letter. AI service connection is not configured yet.",
                    modifier = Modifier.padding(padding)
                )
                "Coach" -> SimpleScreen(
                    title = "Interview Coach",
                    description = "Practice role-specific interview questions and prepare confident answers. AI coaching will be enabled after a secure backend is connected.",
                    modifier = Modifier.padding(padding)
                )
                else -> SimpleScreen(
                    title = "Your Profile",
                    description = "Account, saved jobs, applications, alerts and privacy settings will be available here.",
                    modifier = Modifier.padding(padding)
                )
            }
        }
    }
}

@Composable
fun HomeScreen(
    search: String,
    onSearch: (String) -> Unit,
    onOpen: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(46.dp).background(BrandRed, RoundedCornerShape(14.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Public, contentDescription = null, tint = Color.White)
                }
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("ANIS", color = Navy, fontWeight = FontWeight.ExtraBold, fontSize = 22.sp)
                    Text("GLOBAL JOBS AI", color = BrandRed, fontWeight = FontWeight.Bold, fontSize = 11.sp)
                }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = { onOpen("Profile") }) {
                    Icon(Icons.Default.NotificationsNone, contentDescription = "Notifications", tint = Navy)
                }
            }
        }
        item {
            Column {
                Text("Your next opportunity", fontSize = 26.sp, fontWeight = FontWeight.Bold, color = Navy)
                Spacer(Modifier.height(6.dp))
                Text("Search smarter. Prepare better. Move forward.", color = Color.DarkGray)
            }
        }
        item {
            OutlinedTextField(
                value = search,
                onValueChange = onSearch,
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Job title, skill or country") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                shape = RoundedCornerShape(16.dp)
            )
        }
        item {
            Button(
                onClick = { onOpen("Jobs") },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(14.dp)
            ) {
                Icon(Icons.Default.Search, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Explore Global Jobs")
            }
        }
        item { Text("Career tools", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Navy) }
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                ToolCard("Build your CV", "Create or improve your professional resume", Icons.Default.Description) { onOpen("CV") }
                ToolCard("Interview practice", "Prepare for your next interview", Icons.Default.RecordVoiceOver) { onOpen("Coach") }
                ToolCard("Job applications", "Track saved jobs and application progress", Icons.Default.FolderOpen) { onOpen("Profile") }
                ToolCard("Work visa guide", "Find official work-permit information", Icons.Default.FlightTakeoff) { onOpen("Profile") }
            }
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF3F1))) {
                Column(Modifier.padding(16.dp)) {
                    Text("Trust comes first", color = BrandRed, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.height(5.dp))
                    Text(
                        "We will show job source links and clearly distinguish verified, source-listed and unverified information. Never pay someone for a guaranteed job.",
                        color = Navy
                    )
                }
            }
        }
        item {
            Text(
                "Starter version • Live job feeds and AI services are not connected yet",
                color = Color.Gray,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun ToolCard(title: String, subtitle: String, icon: androidx.compose.ui.graphics.vector.ImageVector, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(44.dp).background(Color(0xFFFFE8E5), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = BrandRed)
            }
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) {
                Text(title, color = Navy, fontWeight = FontWeight.Bold)
                Text(subtitle, color = Color.Gray, fontSize = 12.sp)
            }
            Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color.Gray)
        }
    }
}

@Composable
fun SimpleScreen(title: String, description: String, modifier: Modifier = Modifier) {
    Column(
        modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(Icons.Default.Construction, contentDescription = null, tint = BrandRed, modifier = Modifier.size(54.dp))
        Spacer(Modifier.height(18.dp))
        Text(title, color = Navy, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        Text(description, color = Color.DarkGray)
        Spacer(Modifier.height(18.dp))
        Text("This section is part of the app foundation.", color = Color.Gray, fontSize = 12.sp)
    }
}
