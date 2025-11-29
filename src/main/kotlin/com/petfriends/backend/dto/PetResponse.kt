package com.petfriends.backend.dto

class PetResponse (
    val id: Long,
    val name: String,
    val species: String,
    val breed: String?,
    val age: Int,
    val medicalNotes: String?
)