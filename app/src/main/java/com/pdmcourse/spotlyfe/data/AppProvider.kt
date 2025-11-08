package com.pdmcourse.spotlyfe.data

import android.content.Context
import com.pdmcourse.spotlyfe.data.Repository.placeRepository
import com.pdmcourse.spotlyfe.data.Repository.placeRepositoryImpl
import com.pdmcourse.spotlyfe.data.database.AppDatabase

class AppProvider(context: Context) {
  private val appDatabase = AppDatabase.getDatabase(context)

  fun providePlaceRepository(): placeRepository {
    return placeRepositoryImpl(appDatabase.placeDao())
  }
}