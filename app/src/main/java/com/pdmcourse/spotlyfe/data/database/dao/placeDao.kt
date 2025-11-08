package com.pdmcourse.spotlyfe.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.pdmcourse.spotlyfe.data.database.entities.PlaceEntity
import com.pdmcourse.spotlyfe.data.model.Place
import kotlinx.coroutines.flow.Flow

@Dao
interface placeDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertPlace(placeEntity: PlaceEntity)

    @Query("SELECT * FROM places")
    fun getPlaces(): Flow<List<PlaceEntity>>
}