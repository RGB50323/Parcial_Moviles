package com.pdmcourse.spotlyfe.data.Repository

import com.pdmcourse.spotlyfe.data.database.entities.PlaceEntity
import com.pdmcourse.spotlyfe.data.model.Place
import kotlinx.coroutines.flow.Flow

interface placeRepository {

    fun getPlaces(): Flow<List<PlaceEntity>>
    suspend fun insertPlace(placeEntity: PlaceEntity)

}