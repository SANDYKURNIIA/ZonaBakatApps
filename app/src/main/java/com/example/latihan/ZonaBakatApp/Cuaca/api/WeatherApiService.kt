package com.example.latihan.ZonaBakatApp.Cuaca.api


import com.example.latihan.ZonaBakatApp.Cuaca.model.WeatherModel
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {
    @GET("weather")
    suspend fun getCurrentWeather(
        @Query("q") city: String,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric"
    ): WeatherModel
}
