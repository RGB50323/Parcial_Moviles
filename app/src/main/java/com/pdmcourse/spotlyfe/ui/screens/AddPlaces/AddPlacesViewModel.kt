package com.pdmcourse.spotlyfe.ui.screens.AddPlaces

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.pdmcourse.spotlyfe.data.Repository.placeRepository
import com.pdmcourse.spotlyfe.data.database.entities.PlaceEntity
import kotlinx.coroutines.launch

class AddPlacesViewModel(private val repository: placeRepository) : ViewModel() {

    fun addPlace(name: String, remark: String, latitude: Double?, longitude: Double?) {
        if (latitude == null || longitude == null) return

        val placeEntity = PlaceEntity(
            name = name,
            remark = remark,
            latitude = latitude,
            longitude = longitude
        )

        viewModelScope.launch {
            repository.insertPlace(placeEntity)
        }
    }

    class AddPlacesViewModelFactory(private val repository: placeRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return AddPlacesViewModel(repository) as T
        }
    }
}