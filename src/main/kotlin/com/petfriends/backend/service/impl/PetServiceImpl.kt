package com.petfriends.backend.service.impl

import com.petfriends.backend.dto.PetRequest
import com.petfriends.backend.dto.PetResponse
import com.petfriends.backend.repository.PetRepository
import com.petfriends.backend.repository.UserRepository
import com.petfriends.backend.service.PetService
import org.springframework.stereotype.Service

@Service
class PetServiceImpl(
    private val petRepository: PetRepository,
    private val userRepository: UserRepository
) : PetService {

    override fun createPet(request: PetRequest): PetResponse {
        val owner = userRepository.findById(request.ownerId)
            .orElseThrow { RuntimeException("Owner not found") }

        val pet = Pet(
            name = request.name,
            species = request.species,
            breed = request.breed,
            age = request.age,
            medicalNotes = request.medicalNotes,
            owner = owner
        )

        val saved = petRepository.save(pet)

        return saved.toResponse()
    }

    override fun getPet(id: Long): PetResponse {
        val pet = petRepository.findById(id)
            .orElseThrow { RuntimeException("Pet not found") }

        return pet.toResponse()
    }

    override fun updatePet(id: Long, request: PetRequest): PetResponse {
        val pet = petRepository.findById(id)
            .orElseThrow { RuntimeException("Pet not found") }

        val owner = userRepository.findById(request.ownerId)
            .orElseThrow { RuntimeException("Owner not found") }

        val updated = pet.copy(
            name = request.name,
            species = request.species,
            breed = request.breed,
            age = request.age,
            medicalNotes = request.medicalNotes,
            owner = owner
        )

        return petRepository.save(updated).toResponse()
    }

    override fun deletePet(id: Long) {
        petRepository.deleteById(id)
    }

    override fun getPetsByOwner(ownerId: Long): List<PetResponse> {
        return petRepository.findByOwnerId(ownerId)
            .map { it.toResponse() }
    }

    // -------------------
    // MAPPER EXTENSION
    // -------------------
    private fun Pet.toResponse() = PetResponse(
        id = this.id!!,
        name = this.name,
        species = this.species,
        breed = this.breed,
        age = this.age,
        medicalNotes = this.medicalNotes
    )
}