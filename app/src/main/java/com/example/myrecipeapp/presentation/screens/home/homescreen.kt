package com.example.myrecipeapp.presentation.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MenuOpen
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myrecipeapp.presentation.components.LoadingIndicator
import com.example.myrecipeapp.presentation.viewmodels.homeViewModel
import com.example.myrecipeapp.ui.theme.Myorange

@Composable
fun Homescreen(onRecipeClick :(Int) ->Unit ,
               viewModel: homeViewModel= viewModel()
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Recipes",
                        fontWeight = FontWeight.Bold,
                        color = Color.DarkGray
                    )
                }
            )
        }
    ){
        innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(color = Myorange.copy(alpha=0.02f))
                .padding(innerPadding)


                ){
when{
    viewModel.isloading -> LoadingIndicator(strokeWidth = 1.dp)

    viewModel.errormessage !=null ->{
        Box(modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center)
        {
            Text(
                text=viewModel.errormessage ?: "",
                fontSize=24.sp,
                fontWeight = FontWeight.SemiBold ,
                color=Myorange

            )
            Spacer(modifier = Modifier.height(24.dp) )
            Button(onClick = {viewModel.fetchrecipes()
            },
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 24.dp) ,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Myorange,
                    contentColor = Color.White
                )) {
                Text(
                    "Retry" ,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }


    }
    else ->{
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp) ,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
item(span = { GridItemSpan(currentLineSpan = maxLineSpan)}) {
    HomeHeader()
}
            if(viewModel.categories.size>1) {
                item(span= { GridItemSpan(currentLineSpan = maxLineSpan)}){
                    categorySection(
                        categories = viewModel.categories,
                        selected = viewModel.selectedcategory,
                        onSelected = viewModel::oncategorySelected
                    )
                }

            }
            item(span= { GridItemSpan(currentLineSpan = maxLineSpan)}) {

            SectionHeader(
                title=if (viewModel.selectedcategory=="All") "All recipes" else viewModel.selectedcategory,
                icon = Icons.Default.MenuOpen
            )
            }
            if(viewModel.recipes.isEmpty()){
                item(span= { GridItemSpan(currentLineSpan = maxLineSpan)}){
                    Box(modifier = Modifier.fillMaxWidth()
                        .padding(48.dp) ,
                        contentAlignment = Alignment.Center) {
Text(
    text="No recipes found" ,
    fontSize = 24.sp,
    fontWeight = FontWeight.Bold,
    color=Myorange
)
                    }
                }

            }
            else {
                items(viewModel.recipes, key ={it.id}){
                    recipe->
                   RecipeCard(recipe=recipe,
                       onClick = {onRecipeClick(recipe.id)}
                   )
                }

            }

        }
    }


}

        }

    }



    }
