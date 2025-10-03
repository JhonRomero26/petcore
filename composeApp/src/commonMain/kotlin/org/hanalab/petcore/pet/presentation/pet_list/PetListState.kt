package org.hanalab.petcore.pet.presentation.pet_list

import org.hanalab.petcore.core.presentation.UiText
import org.hanalab.petcore.pet.domain.Pet

data class PetListState(
    val searchQuery: String = "",
    val searchResults: List<Pet> = emptyList(),
    val favoritePets: List<Pet> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: UiText? = null,
)