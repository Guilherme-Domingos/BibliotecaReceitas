package com.example.bibliotecareceitas.data

import kotlinx.coroutines.flow.Flow

class RecipeRepository(private val dao: RecipeDao) {


    val allRecipes: Flow<List<Recipe>> = dao.getAllRecipes()
    val favoriteRecipes: Flow<List<Recipe>> = dao.getFavoriteRecipes()

    suspend fun insertRecipe(recipe: Recipe) {
        dao.insertRecipe(recipe)
    }

    suspend fun updateRecipe(recipe: Recipe) {
        dao.updateRecipe(recipe)
    }

    suspend fun deleteRecipe(recipe: Recipe) {
        dao.deleteRecipe(recipe)
    }

    suspend fun getRecipeById(id: Int): Recipe? {
        return dao.getRecipeById(id)
    }
}
