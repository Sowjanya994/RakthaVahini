package com.example.rakthavahini.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.rakthavahini.ui.navigation.BottomNavBar

@Composable
fun HomeScreen(navController: NavController) {

    Scaffold(

        bottomBar = {
            BottomNavBar(navController)
        }

    ) { padding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFFFEBEE)),
            contentAlignment = Alignment.Center
        ) {

            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Rakta-Vahini",
                    style = MaterialTheme.typography.headlineLarge,
                    color = Color.Red
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Emergency Blood Donor Network",
                    style = MaterialTheme.typography.bodyLarge
                )

                Spacer(modifier = Modifier.height(30.dp))

                // Register Button
                Button(
                    onClick = {
                        navController.navigate("register")
                    }
                ) {
                    Text("Register Donor")
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Search Button
                Button(
                    onClick = {
                        navController.navigate("search")
                    }
                ) {
                    Text("Search Donor")
                }

                Spacer(modifier = Modifier.height(10.dp))

                // Donation Button
                Button(
                    onClick = {
                        navController.navigate("donation")
                    }
                ) {
                    Text("Donation Log")
                } 
            }
        }
    }
}

/*import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFEBEE)),
        contentAlignment = Alignment.Center
    ) {

        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Text(
                text = "Rakta-Vahini",
                style = MaterialTheme.typography.headlineLarge,
                color = Color.Red
            )

            Spacer(modifier = Modifier.height(30.dp))

            // ✅ Register Screen Navigation
            Button(
                onClick = {
                    navController.navigate("register")
                }
            ) {
                Text("Register Donor")
            }

            Spacer(modifier = Modifier.height(10.dp))

            // ✅ Search Screen Navigation
            Button(
                onClick = {
                    navController.navigate("search")
                }
            ) {
                Text("Search Donor")
            }

            Spacer(modifier = Modifier.height(10.dp))

            // ✅ Donation Log Navigation
            Button(
                onClick = {
                    navController.navigate("donation")
                }
            ) {
                Text("Donation Log")
            }
        }
    }
} */