package com.pdmcourse.spotlyfe.ui.screens.SavedPlaces

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.pdmcourse.spotlyfe.data.Repository.placeRepository
import com.pdmcourse.spotlyfe.data.database.entities.PlaceEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class SavedPlacesViewModel(private val repository: placeRepository) : ViewModel() {

    val places: StateFlow<List<PlaceEntity>> = repository.getPlaces()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(1000), emptyList())

    class SavePlacesViewModelFactory(private val repository: placeRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return SavedPlacesViewModel(repository) as T
        }
    }
}