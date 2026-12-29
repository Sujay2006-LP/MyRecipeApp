package com.example.myrecipeapp.presentation.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myrecipeapp.data.remote.KtorClient
import com.example.myrecipeapp.data.remote.RecipeApiService
import com.example.myrecipeapp.data.remote.dto.RecipeDTO
import com.example.myrecipeapp.data.repository.RecipeRepositoryImpl
import com.example.myrecipeapp.domain.repository.RecipeRepository
import kotlinx.coroutines.launch

class RecipeDetailViewModel: ViewModel() {
    private var repository: RecipeRepository = RecipeRepositoryImpl(
        apiService = RecipeApiService(
            KtorClient.client
        )
    )

    var isloading by mutableStateOf(false)
        private set
    var errormessage by mutableStateOf<String?>(null)
        private set
    var recipes by mutableStateOf<RecipeDTO?>(null)
        private set
    fun fetchRecipeDetails(id:Int) {
        isloading = true
        errormessage = null
        viewModelScope.launch {
            try {
                recipes = repository.getrecipeById(id)
            } catch (e: Exception) {
                errormessage = e.message ?: "An unexpected error occurred"
            } finally {
                isloading = false
            }
        }
    }



}