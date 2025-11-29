package com.petfriends.backend.model

import jakarta.persistence.*

@Entity
@Table(name = "pets")
data class Pet(

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    val name: String,

    val species: String,
    val breed: String?,
    val age: Int,

    @Column(name = "medical_notes")
    val medicalNotes: String? = null,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    val owner: User
)