package com.example.featurevotingapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class FeatureViewModel : ViewModel() {
    private val repository = FeatureRepository()
    
    private val _features = MutableLiveData<List<Feature>>()
    val features: LiveData<List<Feature>> = _features
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    init {
        loadFeatures()
    }
    
    fun loadFeatures() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val featureList = repository.getFeatures()
                _features.value = featureList
            } catch (e: Exception) {
                _features.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun addFeature(title: String, description: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val newFeature = repository.createFeature(title, description)
                if (newFeature != null) {
                    loadFeatures() // Refresh the list
                }
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun upvoteFeature(featureId: Int) {
        viewModelScope.launch {
            try {
                val updatedFeature = repository.upvoteFeature(featureId)
                if (updatedFeature != null) {
                    loadFeatures() // Refresh the list
                }
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}