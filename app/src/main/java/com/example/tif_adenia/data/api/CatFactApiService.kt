package com.example.tif_adenia.data.api

import com.example.tif_adenia.data.model.CatFactModel
import retrofit2.http.GET

interface CatFactApiService {
    @GET("fact")
    suspend fun getCatFact(): CatFactModel
}