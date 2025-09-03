package com.example.featurevotingapp

class FeatureRepository {
    private val apiService = NetworkClient.apiService
    
    suspend fun getFeatures(): List<Feature> {
        return try {
            val response = apiService.getFeatures()
            if (response.isSuccessful) {
                response.body() ?: emptyList()
            } else {
                emptyList()
            }
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    suspend fun createFeature(title: String, description: String): Feature? {
        return try {
            val request = CreateFeatureRequest(title, description)
            val response = apiService.createFeature(request)
            if (response.isSuccessful) {
                response.body()
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }
    
    suspend fun upvoteFeature(featureId: Int): Feature? {
        return try {
            val response = apiService.upvoteFeature(featureId)
            if (response.isSuccessful) {
                response.body()
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }
}