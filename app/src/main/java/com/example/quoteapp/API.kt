package com.example.quoteapp

import retrofit2.Response
import retrofit2.http.GET

interface
API {
    @GET("random")
    suspend fun getRandomJoke(): Response<List<Model>>


}
