package com.example.myrecipeapp.presentation.screens.recipe_detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myrecipeapp.presentation.components.LoadingIndicator
import com.example.myrecipeapp.presentation.components.MytopBar
import com.example.myrecipeapp.presentation.components.errorMessage
import com.example.myrecipeapp.presentation.viewmodels.RecipeDetailViewModel
import com.example.myrecipeapp.ui.theme.Myorange

@Composable
fun RecipeDetailScreen(
    recipeId :Int ,
    onBack:() ->Unit ,
    viewModel: RecipeDetailViewModel=viewModel()
) {
    LaunchedEffect(recipeId){
        viewModel.fetchRecipeDetails(recipeId)
    }
    Scaffold(
        topBar = {
            MytopBar(
                title = "Recipe details",
                onBackClick = onBack,
                icon = Icons.AutoMirrored.Filled.ArrowBack
            )
        }
    ) {
        innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize() .padding(innerPadding)
                .background(color= Myorange.copy(alpha=0.02f))
        ) {
            when {
                viewModel.isloading -> LoadingIndicator(strokeWidth = 1.dp)
                viewModel.errormessage !=null ->errorMessage(errorMessage = viewModel.errormessage,
                    onRetry = {viewModel.fetchRecipeDetails(recipeId)})



viewModel.recipes!=null -> {
RecipeDetailContent(details = viewModel.recipes!!)
}


            }



        }

    }

}
