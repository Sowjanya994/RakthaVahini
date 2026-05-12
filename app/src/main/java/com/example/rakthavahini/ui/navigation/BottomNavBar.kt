package com.example.rakthavahini.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun BottomNavBar(navController: NavController) {

    NavigationBar {

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("home")
            },
            icon = {
                Icon(Icons.Default.Home, contentDescription = "Home")
            },
            label = {
                Text("Home")
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("search")
            },
            icon = {
                Icon(Icons.Default.Search, contentDescription = "Search")
            },
            label = {
                Text("Search")
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("donation")
            },
            icon = {
                Icon(
                    Icons.Default.VolunteerActivism,
                    contentDescription = "Donation"
                )
            },
            label = {
                Text("Donate")
            }
        )

        NavigationBarItem(
            selected = false,
            onClick = {
                navController.navigate("register")
            },
            icon = {
                Icon(
                    Icons.Default.Favorite,
                    contentDescription = "Register"
                )
            },
            label = {
                Text("Register")
            }
        )
    }
}