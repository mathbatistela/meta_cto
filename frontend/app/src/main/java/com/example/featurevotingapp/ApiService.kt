package com.example.featurevotingapp

import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    @GET("api/features/")
    suspend fun getFeatures(): Response<List<Feature>>
    
    @POST("api/features/")
    suspend fun createFeature(@Body feature: CreateFeatureRequest): Response<Feature>
    
    @POST("api/features/{id}/upvote/")
    suspend fun upvoteFeature(@Path("id") id: Int): Response<Feature>
}

data class CreateFeatureRequest(
    val title: String,
    val description: String
)