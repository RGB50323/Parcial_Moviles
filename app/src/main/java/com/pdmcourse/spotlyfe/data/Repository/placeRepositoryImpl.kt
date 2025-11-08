package com.pdmcourse.spotlyfe.data.Repository

import com.pdmcourse.spotlyfe.data.database.dao.placeDao
import com.pdmcourse.spotlyfe.data.database.entities.PlaceEntity
import com.pdmcourse.spotlyfe.data.model.Place
import kotlinx.coroutines.flow.Flow

class placeRepositoryImpl (private val placeDao: placeDao): placeRepository {

    override fun getPlaces(): Flow<List<PlaceEntity>> = placeDao.getPlaces()
    override suspend fun insertPlace(placeEntity: PlaceEntity) = placeDao.insertPlace(placeEntity)

}