package com.example.kalavidarabalaga
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalContext
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                KalavidaraBalagaApp()
            }
        }
    }
}

val Brown = Color(0xFF6D2E00)
val LightCream = Color(0xFFFFF8E7)
val Gold = Color(0xFFFFC107)

@Composable
fun KalavidaraBalagaApp() {

    var currentScreen by remember {
        mutableStateOf("splash")
    }

    when (currentScreen) {

        "splash" -> SplashScreen {
            currentScreen = "home"
        }

        "home" -> HomeScreen(
            onSearchClick = {
                currentScreen = "search"
            },
            onProfileClick = {
                currentScreen = "profile"
            }
        )

        "search" -> SearchScreen(
            onBack = {
                currentScreen = "home"
            },
            onTeamClick = {
                currentScreen = "profile"
            }
        )

        "profile" -> ProfileScreen(
            onBack = {
                currentScreen = "home"
            },
            onBooking = {
                currentScreen = "booking"
            },
            onGallery = {
                currentScreen = "gallery"
            }
        )

        "gallery" -> GalleryScreen {
            currentScreen = "profile"
        }

        "booking" -> BookingScreen {
            currentScreen = "profile"
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    onSearchClick: () -> Unit,
    onProfileClick: () -> Unit
) {

    val artForms = listOf(
        "Dollu Kunitha",
        "Pooja Kunitha",
        "Veeragase",
        "Yakshagana"
    )

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text(
                        text = "Kalavidara-Balaga",
                        color = Color.White
                    )
                },

                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = null,
                            tint = Color.White
                        )
                    }
                },

                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Brown
                )
            )
        },

        bottomBar = {

            NavigationBar {

                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = {
                        Icon(Icons.Default.Home, null)
                    },
                    label = {
                        Text("Home")
                    }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = onSearchClick,
                    icon = {
                        Icon(Icons.Default.Search, null)
                    },
                    label = {
                        Text("Search")
                    }
                )

                NavigationBarItem(
                    selected = false,
                    onClick = onProfileClick,
                    icon = {
                        Icon(Icons.Default.Person, null)
                    },
                    label = {
                        Text("Profile")
                    }
                )
            }
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(15.dp)
        ) {

            var searchText by remember {
                mutableStateOf("")
            }

            OutlinedTextField(
                value = searchText,
                onValueChange = {
                    searchText = it
                },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(Icons.Default.Search, null)
                }
            )

            Spacer(modifier = Modifier.height(15.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(15.dp))
                    .background(Brown),
                contentAlignment = Alignment.Center
            ) {

                Text(
                    text = "Bringing Folk Talent\nCloser to You",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Popular Art Forms",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            LazyRow {

                items(artForms) { item ->

                    Card(
                        modifier = Modifier
                            .padding(end = 10.dp)
                            .size(width = 130.dp, height = 100.dp),

                        colors = CardDefaults.cardColors(
                            containerColor = LightCream
                        )
                    ) {

                        Column(
                            modifier = Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {

                            Text(
                                text = item,
                                fontWeight = FontWeight.Bold,
                                color = Brown
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Featured Troupes",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            ArtistCard(
                name = "Sri Mallikarjuna Dollu Kunitha Team",
                district = "Davanagere",
                rating = "4.8",
                onClick = onProfileClick
            )

            ArtistCard(
                name = "Veerabhadra Dollu Kunitha Team",
                district = "Shivamogga",
                rating = "4.7",
                onClick = onProfileClick
            )
        }
    }
}

@Composable
fun ArtistCard(
    name: String,
    district: String,
    rating: String,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable {
                onClick()
            },

        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {

        Row(
            modifier = Modifier.padding(15.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(70.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Brown)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )

                Text(text = district)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {

                repeat(5) {
                    Icon(
                        Icons.Default.Star,
                        contentDescription = null,
                        tint = Gold
                    )
                }

                Spacer(modifier = Modifier.width(4.dp))

                Text(text = rating)
            }

            Icon(
                Icons.Default.Star,
                contentDescription = null,
                tint = Gold
            )

            Text(text = rating)
        }
    }
}

@Composable
fun SplashScreen(onStart: () -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(LightCream)
            .padding(20.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = "Kalavidara-Balaga",
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            color = Brown
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Folk Artist Talent Hub",
            fontSize = 18.sp,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(50.dp))

        Button(
            onClick = onStart,
            colors = ButtonDefaults.buttonColors(
                containerColor = Brown
            ),
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("ENTER")
        }
    }
}

@Composable
fun SearchScreen(
    onBack: () -> Unit,
    onTeamClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(15.dp)
    ) {

        Row(verticalAlignment = Alignment.CenterVertically) {

            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, null)
            }

            Text(
                text = "Search Artists",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        ArtistCard(
            name = "Sri Renuka Dollu Kunitha Team",
            district = "Shivamogga",
            rating = "4.6",
            onClick = onTeamClick
        )
    }
}

@Composable
fun ProfileScreen(
    onBack: () -> Unit,
    onBooking: () -> Unit,
    onGallery: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .background(Brown)
        )

        Column(
            modifier = Modifier.padding(15.dp)
        ) {

            Row(verticalAlignment = Alignment.CenterVertically) {

                IconButton(onClick = onBack) {
                    Icon(Icons.Default.ArrowBack, null)
                }

                Text(
                    text = "Troupe Profile",
                    fontWeight = FontWeight.Bold,
                    fontSize = 22.sp
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = onGallery,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Brown
                )
            ) {

                Text("View Portfolio")
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = onBooking,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF008000)
                )
            ) {

                Text("Book Now")
            }
        }
    }
}

@Composable
fun GalleryScreen(onBack: () -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(15.dp)
    ) {

        Row(verticalAlignment = Alignment.CenterVertically) {

            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, null)
            }

            Text(
                text = "Portfolio Gallery",
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )
        }
    }
}

@Composable
fun BookingScreen(onBack: () -> Unit) {

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(15.dp)
    ) {

        Row(verticalAlignment = Alignment.CenterVertically) {

            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, null)
            }

            Text(
                text = "Booking Inquiry",
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                val intent = Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:9901234567")
                )
                context.startActivity(intent)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF008000)
            )
        ) {

            Icon(Icons.Default.Call, null)

            Spacer(modifier = Modifier.width(8.dp))

            Text("Call Now")
        }
    }
}