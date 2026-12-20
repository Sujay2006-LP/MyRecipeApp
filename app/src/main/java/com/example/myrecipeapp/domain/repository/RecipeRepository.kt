package com.example.myrecipeapp.domain.repository
import com.example.myrecipeapp.data.remote.dto.RecipeDTO
import com.example.myrecipeapp.data.remote.dto.RecipesResponse

interface RecipeRepository {
    suspend fun getAllrecipes() :List<RecipeDTO>
    suspend fun getrecipeById(id:Int) :RecipeDTO
}