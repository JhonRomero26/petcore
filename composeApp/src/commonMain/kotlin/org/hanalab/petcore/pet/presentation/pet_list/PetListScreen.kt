package org.hanalab.petcore.pet.presentation.pet_list

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.hanalab.petcore.pet.domain.Pet
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun PetListScreenRoot(
    viewModel: PetListViewModel = koinViewModel(),
    onPetClick: (Pet) -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    PetListScreen(
        state = state,
        onAction = { action ->
            when(action) {
                is PetListAction.OnPetClick -> onPetClick(action.pet)
                else -> Unit
            }
            viewModel.onAction(action)
        }
    )
}

@Composable
private fun PetListScreen(
    state: PetListState,
    onAction: (PetListAction) -> Unit,
) {
}