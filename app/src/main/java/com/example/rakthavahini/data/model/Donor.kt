package com.example.rakthavahini.data.model

// 1st
/*data class Donor(
    val id: String = "",
    val name: String = "",
    val phone: String = "",
    val bloodGroup: String = "",
    val isAvailable: Boolean = true
) */


data class Donor(
    val id: String = "",
    val name: String = "",
    val phone: String = "",
    val bloodGroup: String = "",
    val isAvailable: Boolean = true,
    val lastDonationDate: Long = 0L
)