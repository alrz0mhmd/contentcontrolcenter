package com.contentcontrolcenter.app.ui.shell

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.contentcontrolcenter.core.domain.model.AppLanguage
import com.contentcontrolcenter.core.domain.model.UserSettings
import com.contentcontrolcenter.core.ui.components.LiquidGlassCard
import kotlinx.coroutines.launch

enum class ShellDestination(val route: String, val titleFa: String, val titleEn: String, val icon: ImageVector) {
    DASHBOARD("dashboard", "داشبورد", "Dashboard", Icons.Default.Home),
    PROJECTS("projects", "پروژه‌ها", "Projects", Icons.Default.Edit),
    TASKS("tasks", "وظایف", "Tasks", Icons.AutoMirrored.Filled.List),
    CALENDAR("calendar", "تقویم", "Calendar", Icons.Default.DateRange),
    FINANCE("finance", "امور مالی", "Finance", Icons.Default.ShoppingCart),
    NOTES("notes", "یادداشت‌ها", "Notes", Icons.Default.Info),
    CONTACTS("contacts", "مخاطبین", "Contacts", Icons.Default.AccountBox),
    GOALS("goals", "اهداف", "Goals", Icons.Default.Star),
    FILES("files", "فایل‌ها", "Files", Icons.Default.Place),
    CUSTOM_DB("custom_db", "پایگاه داده سفارشی", "Custom DB", Icons.Default.Build),
    DOCUMENTS("documents", "اسناد", "Documents", Icons.Default.Edit),
    REPORTS("reports", "گزارش‌ها", "Reports", Icons.Default.Notifications),
    BACKUP("backup", "پشتیبان‌گیری", "Backup", Icons.Default.Lock),
    SETTINGS("settings", "تنظیمات", "Settings", Icons.Default.Settings);
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainShellScreen(
    userSettings: UserSettings,
    onToggleTheme: (Boolean) -> Unit,
    onToggleLanguage: (AppLanguage) -> Unit
) {
    var currentDestination by remember { mutableStateOf(ShellDestination.DASHBOARD) }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val isPersian = userSettings.language == AppLanguage.PERSIAN

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = MaterialTheme.colorScheme.surface
            ) {
                Column(
                    modifier = Modifier
                        .padding(16.dp)
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = "Content Control Center",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(16.dp)
                    )
                    Text(
                        text = if (isPersian) "منوی اصلی" else "Main Menu",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    ShellDestination.entries.forEach { dest ->
                        NavigationDrawerItem(
                            label = { Text(if (isPersian) dest.titleFa else dest.titleEn) },
                            icon = { Icon(dest.icon, contentDescription = dest.titleEn) },
                            selected = currentDestination == dest,
                            onClick = {
                                currentDestination = dest
                                scope.launch { drawerState.close() }
                            },
                            colors = NavigationDrawerItemDefaults.colors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
                                selectedIconColor = MaterialTheme.colorScheme.primary,
                                selectedTextColor = MaterialTheme.colorScheme.primary
                            ),
                            modifier = Modifier.padding(vertical = 2.dp)
                        )
                    }
                }
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = {
                        Text(
                            text = if (isPersian) currentDestination.titleFa else currentDestination.titleEn,
                            style = MaterialTheme.typography.titleLarge
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    },
                    actions = {
                        // Language Toggle
                        IconButton(onClick = {
                            val newLang = if (userSettings.language == AppLanguage.PERSIAN) AppLanguage.ENGLISH else AppLanguage.PERSIAN
                            onToggleLanguage(newLang)
                        }) {
                            Text(
                                text = if (userSettings.language == AppLanguage.PERSIAN) "EN" else "FA",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        // Theme Toggle
                        IconButton(onClick = { onToggleTheme(!userSettings.isDarkTheme) }) {
                            Text(
                                text = if (userSettings.isDarkTheme) "☀️" else "🌙",
                                style = MaterialTheme.typography.titleLarge
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                )
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .background(MaterialTheme.colorScheme.background)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                PlaceholderFeatureScreen(destination = currentDestination, isPersian = isPersian)
            }
        }
    }
}

@Composable
fun PlaceholderFeatureScreen(destination: ShellDestination, isPersian: Boolean) {
    LiquidGlassCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(24.dp)
        ) {
            Icon(
                imageVector = destination.icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(8.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = if (isPersian) destination.titleFa else destination.titleEn,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (isPersian) "ماژول ${destination.titleFa} آماده و فعال است." else "${destination.titleEn} module active and ready.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
        }
    }
}
