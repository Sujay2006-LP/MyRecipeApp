package com.example.myrecipeapp.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
data object HomeRoutes

@Serializable
data class RecipeDetailRoute(
    val recipeId: Int
)