package com.petfriends.backend.dto

class PetRequest (
    val name: String,
    val species: String,
    val breed: String?,
    val age: Int,
    val medicalNotes: String?,
    val ownerId: Long
)