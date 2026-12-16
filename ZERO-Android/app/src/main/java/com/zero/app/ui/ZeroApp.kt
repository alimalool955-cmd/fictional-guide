package com.zero.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class Destination(val title: String, val icon: ImageVector)

private val destinations = listOf(
    Destination("الرئيسية", Icons.Default.Home),
    Destination("التخطيط", Icons.Default.CalendarMonth),
    Destination("التعليم", Icons.Default.School),
    Destination("المكتبة", Icons.Default.MenuBook),
    Destination("اللياقة", Icons.Default.FitnessCenter),
    Destination("الأهداف", Icons.Default.Flag),
    Destination("التقدم", Icons.Default.Insights),
    Destination("الملاحظات", Icons.Default.Notes)
)

@Composable
fun ZeroApp() {
    var selected by remember { mutableIntStateOf(0) }
    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            NavigationBar(containerColor = MaterialTheme.colorScheme.surface) {
                destinations.take(5).forEachIndexed { index, destination ->
                    NavigationBarItem(
                        selected = selected == index,
                        onClick = { selected = index },
                        icon = { Icon(destination.icon, contentDescription = destination.title) },
                        label = { Text(destination.title, fontSize = 10.sp) }
                    )
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            Header()
            when (selected) {
                0 -> HomeScreen(onNavigate = { selected = it })
                1 -> FeatureScreen("التخطيط والجداول", "نظّم يومك ومواعيدك ومهامك.")
                2 -> FeatureScreen("التعليم والمحاضرات", "أدر المواد والمحاضرات وتابع ما أنجزته.")
                3 -> FeatureScreen("الكتب والمكتبة", "اجمع كتبك وسجّل تقدم القراءة.")
                4 -> FeatureScreen("اللياقة والبوكس", "سجّل جلسات التدريب وأيام الراحة.")
                5 -> FeatureScreen("الأهداف والتطوير", "قسّم أهدافك إلى خطوات قابلة للمتابعة.")
                6 -> FeatureScreen("متابعة التقدم", "تابع إنجازاتك عبر أقسام ZERO.")
                else -> FeatureScreen("الملاحظات والأفكار", "احتفظ بأفكارك وملاحظاتك في مكان واحد.")
            }
        }
    }
}

@Composable
private fun Header() {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text("ZERO", color = MaterialTheme.colorScheme.primary, fontSize = 27.sp, fontWeight = FontWeight.Bold)
            Text("BUILD YOUR FUTURE", color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 9.sp, letterSpacing = 2.sp)
        }
        IconButton(onClick = {}) {
            Icon(Icons.Default.Settings, contentDescription = "الإعدادات", tint = MaterialTheme.colorScheme.primary)
        }
    }
}

@Composable
private fun HomeScreen(onNavigate: (Int) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Text("مرحبًا بك في ZERO", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("مساحتك لتنظيم يومك وتطوير نفسك.", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("مساحة اليوم", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                    Text("ابدأ بإضافة مهامك وأهدافك لهذا اليوم.")
                    OutlinedButton(onClick = { onNavigate(1) }) { Text("افتح التخطيط") }
                }
            }
        }
        item {
            Text("أقسام ZERO", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        }
        items(destinations.drop(1)) { destination ->
            Card(
                onClick = {
                    val index = destinations.indexOf(destination)
                    onNavigate(index)
                },
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
            ) {
                Row(
                    Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Icon(destination.icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Text(destination.title, fontWeight = FontWeight.Medium)
                    Spacer(Modifier.weight(1f))
                    Icon(Icons.Default.ChevronLeft, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
private fun FeatureScreen(title: String, description: String) {
    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Text(description, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
            Column(Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("القسم جاهز للتطوير", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.SemiBold)
                Text("هذه هي نقطة البداية. سنضيف وظائف القسم وقاعدة بياناته في مراحل التطوير التالية.")
            }
        }
    }
}
