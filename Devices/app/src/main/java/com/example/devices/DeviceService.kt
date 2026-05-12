package com.example.devices

import retrofit2.http.GET

interface DeviceService {
    @GET(Constants.OBJECTS_PATH)
  suspend  fun getAllDevices(): List<Device>
  @GET(Constants.OBJECTS_PATH + Constants.OBJECT_PATH)
    suspend fun getDevice(): Device
}