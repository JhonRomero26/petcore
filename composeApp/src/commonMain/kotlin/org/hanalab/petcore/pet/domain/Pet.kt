package org.hanalab.petcore.pet.domain

abstract interface Pet {
    val id: String
    val name: String
    val age: String
    val race: String
    val gender: String
    val weight: String
    val height: String
    val image: String
    val size: String
}