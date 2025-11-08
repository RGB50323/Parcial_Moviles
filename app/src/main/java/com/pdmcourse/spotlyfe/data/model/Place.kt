package com.pdmcourse.spotlyfe.data.model

import com.pdmcourse.spotlyfe.data.database.entities.PlaceEntity

data class Place(
  val name: String,
  val remark: String,
  val latitude: Double,
  val longitude: Double,
)

fun Place.toEntity() = PlaceEntity(
  name = this.name,
  remark = this.remark,
  latitude = this.latitude,
  longitude = this.longitude
)

fun PlaceEntity.toPlace() = Place(
  name = this.name,
  remark = this.remark,
  latitude = this.latitude,
  longitude = this.longitude
)