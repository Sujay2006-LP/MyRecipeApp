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

class homeViewModel: ViewModel() {
    private val repository: RecipeRepository= RecipeRepositoryImpl(apiService = RecipeApiService(
        KtorClient.client))

    var isloading by mutableStateOf(false)
private set
    var errormessage by mutableStateOf<String?>(null)
    private set
    var recipes by mutableStateOf<List<RecipeDTO>>(emptyList())
    private set

    var categories by mutableStateOf<List<String>>(listOf("All"))
        private set

    var selectedcategory by mutableStateOf("All")
        private set

    private var allrecipes : List<RecipeDTO> =emptyList()

    init {
        fetchrecipes()
    }
    fun fetchrecipes() {
        isloading = true
        errormessage=null
        viewModelScope.launch {
            try {
                val result=repository.getAllrecipes()
                allrecipes=result

                val cuisines = result.map { it.cuisine }.distinct()
                categories = listOf("All") + cuisines
                applyfilters()
            }
            catch (e: Exception){
                errormessage=e.message?:"An unexpected error occured "
            }
            finally {
                isloading=false

            }

        }
    }
    fun oncategorySelected(category: String) {
        selectedcategory=category
        applyfilters()
    }

    private fun applyfilters() {
        recipes=if(selectedcategory=="All") allrecipes
        else allrecipes.filter {it.cuisine==selectedcategory  }
    }

}