package com.petfriends.backend.repository

import org.springframework.data.jpa.repository.JpaRepository

interface PetRepository : JpaRepository<Pet, Long> {
    fun findByOwnerId(ownerId: Long): List<Pet>
}