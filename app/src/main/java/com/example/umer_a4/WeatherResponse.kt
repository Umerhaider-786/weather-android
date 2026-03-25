package com.example.umer_a4

data class WeatherResponse(
    val location: Location,
    val current: Current
)

data class Location(
    val name: String,
    val region: String,
    val country: String
)

data class Current(
    val temp_c: Double,
    val feelslike_c: Double,
    val wind_kph: Double,
    val wind_dir: String,
    val humidity: Int,
    val uv: Double,
    val vis_km: Double,
    val condition: Condition
)

data class Condition(
    val text: String,
    val icon: String
)