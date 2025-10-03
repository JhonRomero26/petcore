package org.hanalab.petcore.pet.domain

data class Dog(
    override val id: String,
    override val name: String,
    override val age: String,
    override val race: String,
    override val gender: String,
    override val weight: String,
    override val height: String,
    override val image: String,
    override val size: String,
): Pet
