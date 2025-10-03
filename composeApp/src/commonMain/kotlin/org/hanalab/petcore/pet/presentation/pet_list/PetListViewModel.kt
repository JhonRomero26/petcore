package org.hanalab.petcore.pet.presentation.pet_list

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class PetListViewModel: ViewModel() {
    private val _state = MutableStateFlow(PetListState())
    val state = _state.asStateFlow()

    fun onAction(action: PetListAction) {
        when(action) {
            is PetListAction.OnPetClick -> {

            }
            is PetListAction.OnFavoriteClick -> {
                _state.update {
                    it.copy(favoritePets = it.favoritePets + action.pet)
                }
            }
            is PetListAction.OnSearchQueryChange -> {
                _state.update {
                    it.copy(searchQuery = action.query)
                }
            }
        }
    }
}