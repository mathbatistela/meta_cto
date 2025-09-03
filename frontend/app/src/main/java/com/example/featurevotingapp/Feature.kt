package com.example.featurevotingapp

import com.google.gson.annotations.SerializedName

data class Feature(
    @SerializedName("id")
    val id: Int,
    
    @SerializedName("title")
    val title: String,
    
    @SerializedName("description")
    val description: String,
    
    @SerializedName("upvotes")
    val upvotes: Int,
    
    @SerializedName("created_at")
    val createdAt: String
)