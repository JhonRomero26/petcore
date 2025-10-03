package org.hanalab.petcore.pet.presentation.pet_list

import org.hanalab.petcore.pet.domain.Pet

sealed interface PetListAction {
    data class OnSearchQueryChange(val query: String): PetListAction
    data class OnPetClick(val pet: Pet): PetListAction
    data class OnFavoriteClick(val pet: Pet): PetListAction
}
