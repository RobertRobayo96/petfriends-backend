package com.petfriends.backend.service

import com.petfriends.backend.dto.PetRequest
import com.petfriends.backend.dto.PetResponse

interface PetService {
    fun createPet(request: PetRequest): PetResponse

    fun getPet(id: Long): PetResponse

    fun updatePet(id: Long, request: PetRequest): PetResponse

    fun deletePet(id: Long)

    fun getPetsByOwner(ownerId: Long): List<PetResponse>
}