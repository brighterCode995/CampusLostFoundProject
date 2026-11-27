package com.campus.lostfound

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.campus.lostfound.data.model.ItemType
import com.campus.lostfound.ui.navigation.AppNavHost
import com.campus.lostfound.ui.navigation.Routes
import com.campus.lostfound.ui.theme.Primary
import com.campus.lostfound.ui.theme.ScreenBg
import com.campus.lostfound.ui.theme.TextDark
import com.campus.lostfound.ui.theme.TextHint
import com.campus.lostfound.viewmodel.MainViewModel

private data class Tab(val label: String, val icon: ImageVector, val route: String, val matches: Set<String>)

private val tabs = listOf(
    Tab("Home", Icons.Outlined.Home, Routes.HOME, setOf(Routes.HOME)),
    Tab("Search", Icons.Outlined.Search, Routes.SEARCH, setOf(Routes.SEARCH)),
    Tab("Report", Icons.Outlined.AddCircleOutline, Routes.report(ItemType.LOST), setOf(Routes.REPORT)),
    Tab("Profile", Icons.Outlined.Person, Routes.PROFILE, setOf(Routes.PROFILE, Routes.MY_REPORTS))
)

@Composable
fun LostFoundApp() {
    val nav = rememberNavController()
    val vm: MainViewModel = viewModel()
    val route = nav.currentBackStackEntryAsState().value?.destination?.route

    Scaffold(
        containerColor = ScreenBg,
        bottomBar = { if (route in Routes.bottomBarRoutes) BottomBar(nav, route) }
    ) { padding -> AppNavHost(nav, vm, Modifier.padding(padding)) }
}

@Composable
private fun BottomBar(nav: NavHostController, current: String?) {
    Surface(
        color = Color.White,
        tonalElevation = 6.dp,
        shadowElevation = 8.dp,
        border = BorderStroke(1.dp, Color(0xFFF1F5F9))
    ) {
        NavigationBar(
            containerColor = Color.White,
            tonalElevation = 0.dp,
            modifier = Modifier.clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
        ) {
            tabs.forEach { tab ->
                val selected = current in tab.matches
                NavigationBarItem(
                    selected = selected,
                    onClick = {
                        nav.navigate(tab.route) {
                            popUpTo(Routes.HOME) { saveState = false }
                            launchSingleTop = true
                        }
                    },
                    icon = { Icon(tab.icon, tab.label) },
                    label = { Text(tab.label, fontSize = 12.sp, fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Primary,
                        selectedTextColor = Primary,
                        unselectedIconColor = TextHint,
                        unselectedTextColor = TextHint,
                        indicatorColor = Primary.copy(alpha = 0.12f)
                    )
                )
            }
        }
    }
}
