package com.example.athkare  // غير حسب باكج مشروعك

import com.example.athkare.models.PrayerTimesResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface PrayerApiService {
    @GET("v1/timingsByCity")
    suspend fun getPrayerTimesByCity(
        @Query("city") city: String,
        @Query("country") country: String = "Jordan", // غيّر حسب المدينة
        @Query("method") method: Int = 2
    ): Response<PrayerTimesResponse>
}