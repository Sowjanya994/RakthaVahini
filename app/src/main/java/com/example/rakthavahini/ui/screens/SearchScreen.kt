package com.example.rakthavahini.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.rakthavahini.data.model.Donor
import com.example.rakthavahini.data.repository.DonorRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(navController: NavController) {

    val repository = remember { DonorRepository() }
    val context = LocalContext.current   // ✅ REQUIRED FOR CALL

    var donors by remember { mutableStateOf(listOf<Donor>()) }
    var selectedBloodGroup by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    val bloodGroups = listOf("A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-")

    // ✅ LOAD DATA FROM FIREBASE
    LaunchedEffect(Unit) {
        repository.getDonors { result ->
            donors = result
        }
    }

    // ✅ 90-DAY ELIGIBILITY LOGIC
    val ninetyDaysInMillis = 90L * 24 * 60 * 60 * 1000

    val filteredDonors = donors.filter {

        val isBloodMatch =
            selectedBloodGroup.isEmpty() || it.bloodGroup == selectedBloodGroup

        val isEligible =
            it.lastDonationDate == 0L ||
            (System.currentTimeMillis() - it.lastDonationDate) >= ninetyDaysInMillis

        isBloodMatch && it.isAvailable && isEligible
    }

    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text("Search Donors") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                text = "Find Nearby Eligible Donors",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(15.dp))

            // BLOOD GROUP FILTER
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedBloodGroup,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Filter Blood Group") },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    bloodGroups.forEach {
                        DropdownMenuItem(
                            text = { Text(it) },
                            onClick = {
                                selectedBloodGroup = it
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // LIST
            LazyColumn {

                items(filteredDonors) { donor ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        elevation = CardDefaults.cardElevation(5.dp)
                    ) {

                        Column(modifier = Modifier.padding(16.dp)) {

                            Text(
                                text = donor.name,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Spacer(modifier = Modifier.height(5.dp))

                            Text("Blood Group: ${donor.bloodGroup}")
                            Text("Phone: ${donor.phone}")

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = if (donor.isAvailable)
                                    "Available"
                                else
                                    "Not Available",
                                color = if (donor.isAvailable)
                                    MaterialTheme.colorScheme.primary
                                else
                                    MaterialTheme.colorScheme.error
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            // ✅ REAL CALL BUTTON
                            Button(
                                onClick = {

                                    val intent = Intent(Intent.ACTION_DIAL).apply {
                                        data = Uri.parse("tel:${donor.phone}")
                                    }

                                    context.startActivity(intent)
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Default.Call, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Contact Donor")
                            }
                        }
                    }
                }
            }
        }
    }
}



//3rd
/*import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.rakthavahini.data.model.Donor
import com.example.rakthavahini.data.repository.DonorRepository


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(navController: NavController) {

    val repository = remember { DonorRepository() }

    var donors by remember { mutableStateOf(listOf<Donor>()) }
    var selectedBloodGroup by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    val bloodGroups = listOf("A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-")

    // ✅ LOAD DATA FROM FIREBASE
    LaunchedEffect(Unit) {
        repository.getDonors { result ->
            donors = result
        }
    }

    // ✅ 90-DAY ELIGIBILITY LOGIC
    val ninetyDaysInMillis = 90L * 24 * 60 * 60 * 1000

    val filteredDonors = donors.filter {

        val isBloodMatch =
            selectedBloodGroup.isEmpty() || it.bloodGroup == selectedBloodGroup

        val isEligible =
            (System.currentTimeMillis() - it.lastDonationTime) >= ninetyDaysInMillis

        isBloodMatch && it.isAvailable && isEligible
    }

    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text("Search Donors") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                text = "Find Nearby Eligible Donors",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(15.dp))

            // BLOOD GROUP FILTER
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedBloodGroup,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Filter Blood Group") },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    bloodGroups.forEach {
                        DropdownMenuItem(
                            text = { Text(it) },
                            onClick = {
                                selectedBloodGroup = it
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // LIST
            LazyColumn {

                items(filteredDonors) { donor ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        elevation = CardDefaults.cardElevation(5.dp)
                    ) {

                        Column(modifier = Modifier.padding(16.dp)) {

                            Text(
                                text = donor.name,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Spacer(modifier = Modifier.height(5.dp))

                            Text("Blood Group: ${donor.bloodGroup}")
                            Text("Phone: ${donor.phone}")

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = if (donor.isAvailable)
                                    "Available"
                                else
                                    "Not Available",
                                color = if (donor.isAvailable)
                                    MaterialTheme.colorScheme.primary
                                else
                                    MaterialTheme.colorScheme.error
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Button(
                                onClick = { /* call intent later */ },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Default.Call, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Contact Donor")
                            }
                        }
                    }
                }
            }
        }
    }
}  */



// 2nd
/*import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.rakthavahini.data.model.Donor
import com.example.rakthavahini.data.repository.DonorRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(navController: NavController) {

    val repository = remember { DonorRepository() }

    var donors by remember { mutableStateOf(listOf<Donor>()) }
    var selectedBloodGroup by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    val bloodGroups = listOf("A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-")

    // ✅ LOAD DATA FROM FIREBASE
    LaunchedEffect(Unit) {
        repository.getDonors { result ->
            donors = result
        }
    }

    // ✅ FILTER LOGIC
    val filteredDonors = donors.filter {
        (selectedBloodGroup.isEmpty() || it.bloodGroup == selectedBloodGroup)
    }

    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text("Search Donors") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                text = "Find Nearby Donors",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(15.dp))

            // BLOOD GROUP FILTER
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedBloodGroup,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Filter Blood Group") },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    bloodGroups.forEach {
                        DropdownMenuItem(
                            text = { Text(it) },
                            onClick = {
                                selectedBloodGroup = it
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // LIST
            LazyColumn {

                items(filteredDonors) { donor ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        elevation = CardDefaults.cardElevation(5.dp)
                    ) {

                        Column(modifier = Modifier.padding(16.dp)) {

                            Text(
                                text = donor.name,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Spacer(modifier = Modifier.height(5.dp))

                            Text("Blood Group: ${donor.bloodGroup}")
                            Text("Phone: ${donor.phone}")

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = if (donor.isAvailable)
                                    "Available"
                                else
                                    "Not Available",
                                color = if (donor.isAvailable)
                                    MaterialTheme.colorScheme.primary
                                else
                                    MaterialTheme.colorScheme.error
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Button(
                                onClick = { /* later call intent */ },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(Icons.Default.Call, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Contact Donor")
                            }
                        }
                    }
                }
            }
        }
    }
} */


// 1st
/*import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(navController: NavController) {

    var selectedBloodGroup by remember { mutableStateOf("") }
    var expanded by remember { mutableStateOf(false) }

    val bloodGroups = listOf("A+", "A-", "B+", "B-", "O+", "O-", "AB+", "AB-")

    val donors = listOf(
        Donor("Ravi", "A+", true),
        Donor("Meena", "O+", false),
        Donor("Arjun", "B+", true),
        Donor("Kiran", "AB-", true)
    )

    val filteredDonors = donors.filter {
        (selectedBloodGroup.isEmpty() || it.bloodGroup == selectedBloodGroup) && it.isAvailable
    }

    // ✅ SCaffold ADDED HERE
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Search Donors") },

                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                text = "Search Donors",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            // BLOOD GROUP FILTER
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedBloodGroup,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Select Blood Group") },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    bloodGroups.forEach {
                        DropdownMenuItem(
                            text = { Text(it) },
                            onClick = {
                                selectedBloodGroup = it
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // LIST
            LazyColumn {
                items(filteredDonors) { donor ->
                    DonorCard(donor)
                }
            }
        }
    }
}

@Composable
fun DonorCard(donor: Donor) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = donor.name, style = MaterialTheme.typography.titleMedium)
            Text(text = "Blood Group: ${donor.bloodGroup}")

            if (donor.isAvailable) {
                Text(text = "Available", color = MaterialTheme.colorScheme.primary)
            } else {
                Text(text = "Not Available", color = MaterialTheme.colorScheme.error)
            }
        }
    }
}

// Dummy model
data class Donor(
    val name: String,
    val bloodGroup: String,
    val isAvailable: Boolean
) */


 // Second

/*import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

data class Donor(
    val name: String,
    val bloodGroup: String,
    val distance: String,
    val isAvailable: Boolean
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(navController: NavController) {

    var selectedRadius by remember { mutableStateOf("10 KM") }

    val donors = listOf(
        Donor("Ravi Kumar", "A+", "4 KM", true),
        Donor("Meena", "O+", "8 KM", true),
        Donor("Arjun", "B+", "12 KM", false),
        Donor("Kiran", "AB-", "6 KM", true)
    )

    Scaffold(

        topBar = {
            TopAppBar(
                title = {
                    Text("Search Donors")
                },

                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack()
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        },

        bottomBar = {
            com.example.rakthavahini.ui.navigation.BottomNavBar(navController)
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            Text(
                text = "Search Nearby Eligible Donors",
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Radius Filter
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {

                FilterChip(
                    selected = selectedRadius == "10 KM",
                    onClick = {
                        selectedRadius = "10 KM"
                    },
                    label = {
                        Text("10 KM")
                    }
                )

                FilterChip(
                    selected = selectedRadius == "20 KM",
                    onClick = {
                        selectedRadius = "20 KM"
                    },
                    label = {
                        Text("20 KM")
                    }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            LazyColumn {

                items(donors) { donor ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),

                        shape = RoundedCornerShape(16.dp),

                        elevation = CardDefaults.cardElevation(6.dp)
                    ) {

                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {

                            Row(
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {

                                Text(
                                    text = donor.name,
                                    style = MaterialTheme.typography.titleMedium
                                )

                                Surface(
                                    shape = RoundedCornerShape(50),
                                    color = Color.Red
                                ) {

                                    Text(
                                        text = donor.bloodGroup,
                                        color = Color.White,
                                        modifier = Modifier.padding(
                                            horizontal = 12.dp,
                                            vertical = 4.dp
                                        )
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Text("Distance: ${donor.distance}")

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = if (donor.isAvailable)
                                    "Available"
                                else
                                    "Not Available",

                                color = if (donor.isAvailable)
                                    Color(0xFF2E7D32)
                                else
                                    Color.Red
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            Button(
                                onClick = {

                                },
                                modifier = Modifier.fillMaxWidth()
                            ) {

                                Icon(
                                    imageVector = Icons.Default.Call,
                                    contentDescription = null
                                )

                                Spacer(modifier = Modifier.width(8.dp))

                                Text("Contact Donor")
                            }
                        }
                    }
                }
            }
        }
    }
} */