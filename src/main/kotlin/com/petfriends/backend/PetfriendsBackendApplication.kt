package com.petfriends.backend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class PetfriendsBackendApplication

fun main(args: Array<String>) {
	runApplication<PetfriendsBackendApplication>(*args)
}
