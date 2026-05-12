package com.example.rakthavahini.data.repository

import com.example.rakthavahini.data.model.Donor
import com.google.firebase.firestore.FirebaseFirestore

class DonorRepository {

    private val db = FirebaseFirestore.getInstance()
    private val donorCollection = db.collection("donors")

    // ✅ ADD DONOR
    fun addDonor(donor: Donor, onResult: (Boolean) -> Unit) {

        val id = donorCollection.document().id
        val newDonor = donor.copy(id = id)

        donorCollection.document(id)
            .set(newDonor)
            .addOnSuccessListener {
                onResult(true)
            }
            .addOnFailureListener {
                onResult(false)
            }
    }

    // ✅ GET ALL DONORS
    fun getDonors(onResult: (List<Donor>) -> Unit) {

        donorCollection.get()
            .addOnSuccessListener { snapshot ->

                val list = snapshot.documents.mapNotNull {
                    it.toObject(Donor::class.java)
                }

                onResult(list)
            }
            .addOnFailureListener {
                onResult(emptyList())
            }
    }
}