package com.ndroid.p2

import android.R.style.Theme
import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.text.TextAutoSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.DensityMedium
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.DrawerState
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LargeTopAppBar
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarDefaults
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ndroid.p2.screens.AlbumScreen
import com.ndroid.p2.screens.HomeScreen
import com.ndroid.p2.screens.LoginScreen
import com.ndroid.p2.screens.PlayListScreen
import com.ndroid.p2.screens.SongScreen
import com.ndroid.p2.ui.theme.P2Theme
import com.ndroid.p2.utils.AppNavigation
import com.ndroid.p2.utils.SharePreferenceManger
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch
import javax.inject.Inject


@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var sharePreferenceManger: SharePreferenceManger

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            P2Theme {
                AppNavigation(sharePreferenceManger = sharePreferenceManger)
            }
        }
    }
}

@Composable
fun LoginNavigation(sharePreferenceManger: SharePreferenceManger) {
    val navController = rememberNavController()

    // Determine start destination based on token
    val startDestination = if (sharePreferenceManger.accessToken?.isNotEmpty() == true) {
        "playlist"
    } else {
        "login"
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable("login") {
//            LoginScreen(
//                onNavigateToPlayList = {
//                    navController.navigate("playlist") {
//                        popUpTo("login") { inclusive = true }
//                    }
//                }
//            )
        }
        composable("playlist") {
//            PlayListScreen(
//                onLogoutClick = {
//                    navController.navigate("login"){
//                        popUpTo("playlist") { inclusive = true }
//                    }
//                }
//            )
//        }
        }

    }
}

@Composable
fun CustomNavHost(
    navController: NavHostController, startDestination: Destination, paddingValues: PaddingValues
) {
    val context = LocalContext.current

    NavHost(
        navController = navController,
        startDestination = startDestination.route,
        modifier = Modifier.padding(paddingValues)
    ) {
//        composable(Destination.SONGS.route) { SongScreen() }
//        composable(Destination.PLAYLISTS.route) { PlayListScreen() }
//        composable(Destination.ALBUM.route) { AlbumScreen() }
    }
}

//@Composable
//fun ShowScreen(context: Context, label: String) {
//    Text(text = label)
//}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomNavBar() {
    val pages = Destination.entries
    val pageState = rememberPagerState(initialPage = Destination.SONGS.ordinal, pageCount = { 3 })
    val coroutineScope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    // ✅ Drawer must wrap the Scaffold
    ModalNavigationDrawer(
        drawerState = drawerState, drawerContent = {
            ModalDrawerSheet {
                Text(
                    "Nityen Hembram",
                    modifier = Modifier.padding(16.dp),
                    autoSize = TextAutoSize.StepBased(
                        TextUnit(10f, TextUnitType.Sp), TextUnit(20f, TextUnitType.Sp)
                    )
                )
                HorizontalDivider()
                NavigationDrawerItem(
                    label = { Text(text = "Settings") },
                    selected = false,
                    onClick = {
                        coroutineScope.launch {
                            drawerState.close()
                        }
                    })
            }
        }) {
        Scaffold(modifier = Modifier.fillMaxSize(), topBar = {
            TopAppBar(
                title = { Text("Simple App") }, colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                ), navigationIcon = {
                    IconButton(onClick = {
                        coroutineScope.launch {
                            drawerState.open()
                        } // ✅ Works now
                    }) {
                        Icon(Icons.Filled.Menu, contentDescription = "Menu")
                    }
                })
        }, bottomBar = {
            NavigationBar(windowInsets = NavigationBarDefaults.windowInsets) {
                Destination.entries.forEachIndexed { index, destination ->
                    NavigationBarItem(selected = pageState.currentPage == index, onClick = {
                        coroutineScope.launch {
                            pageState.animateScrollToPage(index)
                        }
                    }, icon = {
                        Icon(
                            destination.icon,
                            contentDescription = destination.contentDescription
                        )
                    }, label = { Text(destination.label) })
                }
            }
        }) { innerPadding ->
            HorizontalPager(
                state = pageState, modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) { page ->
//                when (pages[page]) {
//                    Destination.SONGS -> SongScreen()
//                    Destination.ALBUM -> AlbumScreen()
//                    Destination.PLAYLISTS -> PlayListScreen()
//                }
            }
        }
    }
}

//2512tinamarndi**


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyAppBar(drawerState: DrawerState, scope: CoroutineScope) {
    Scaffold(topBar = {
        TopAppBar(
            title = { Text("Simple app") }, colors = TopAppBarDefaults.topAppBarColors(
                MaterialTheme.colorScheme.primary,
                titleContentColor = MaterialTheme.colorScheme.surface
            ), navigationIcon = {
                IconButton(
                    onClick = {
                        scope.launch { drawerState.open() }
                    },
                ) {
                    Icon(
                        imageVector = Icons.Filled.Menu, contentDescription = "Menu"
                    )
                }
            })
    }) { innerPadding ->
    }
}

enum class Destination(
    val route: String, val label: String, val icon: ImageVector, val contentDescription: String
) {
    SONGS("songs", "Songs", Icons.Default.Call, "Songs"), ALBUM(
        "album",
        "Album",
        Icons.Default.AccountBox,
        "Album"
    ),
    PLAYLISTS("playlist", "Playlist", Icons.Default.Build, "Playlist")
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(text = "Hello $name!", modifier = modifier)
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    P2Theme {
        CustomNavBar();
        Greeting("Android")
    }
}
