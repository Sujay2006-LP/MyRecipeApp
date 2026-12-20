package com.example.myrecipeapp.data.repository

import com.example.myrecipeapp.data.remote.RecipeApiService
import com.example.myrecipeapp.data.remote.dto.RecipeDTO
import com.example.myrecipeapp.domain.repository.RecipeRepository

class RecipeRepositoryImpl (private val apiService: RecipeApiService): RecipeRepository{
    override suspend fun getAllrecipes(): List<RecipeDTO> {
        return apiService.getAllrecipe().recipes
    }

    override suspend fun getrecipeById(id: Int):RecipeDTO{
        return apiService.getrecipeByID(id)
    }
}