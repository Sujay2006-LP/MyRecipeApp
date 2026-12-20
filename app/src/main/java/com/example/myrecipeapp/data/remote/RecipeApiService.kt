package com.example.myrecipeapp.data.remote

import com.example.myrecipeapp.data.remote.dto.AddRecipeRequest
import com.example.myrecipeapp.data.remote.dto.RecipeDTO
import com.example.myrecipeapp.data.remote.dto.RecipesResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.post
import io.ktor.http.contentType
import io.ktor.client.request.setBody
import io.ktor.http.ContentType


class RecipeApiService(private val client : HttpClient) {

    suspend fun getAllrecipe(): RecipesResponse{
        return client.get(urlString = "${KtorClient.BaseUrl}recipes").body()
    }
    suspend fun getrecipeByID (id:Int): RecipeDTO{
        return client.get(urlString = "${KtorClient.BaseUrl}recipes/$id").body()
    }
    suspend fun addRecipe(request: AddRecipeRequest){
        client.post(urlString = "${KtorClient.BaseUrl}recipes/add"){
           contentType(ContentType.Application.Json)
            setBody(request)
        }


    }




}