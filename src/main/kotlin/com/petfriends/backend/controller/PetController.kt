package com.petfriends.backend.controller

import com.petfriends.backend.dto.PetRequest
import com.petfriends.backend.dto.PetResponse
import com.petfriends.backend.service.PetService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/pets")
class PetController(
    private val petService: PetService
) {

    @PostMapping
    fun createPet(@RequestBody req: PetRequest): PetResponse =
        petService.createPet(req)

    @GetMapping("/{id}")
    fun getPet(@PathVariable id: Long): PetResponse =
        petService.getPet(id)

    @PutMapping("/{id}")
    fun updatePet(
        @PathVariable id: Long,
        @RequestBody req: PetRequest
    ): PetResponse = petService.updatePet(id, req)

    @DeleteMapping("/{id}")
    fun deletePet(@PathVariable id: Long) =
        petService.deletePet(id)

    @GetMapping("/owner/{ownerId}")
    fun getByOwner(@PathVariable ownerId: Long): List<PetResponse> =
        petService.getPetsByOwner(ownerId)
}