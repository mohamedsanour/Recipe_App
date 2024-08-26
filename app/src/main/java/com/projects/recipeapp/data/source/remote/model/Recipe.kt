package com.projects.recipeapp.data.source.remote.model

import com.projects.recipeapp.data.source.local.MealDB


data class MealDetail(
        val dateModified: Any,
        val idMeal: String,
        val strArea: String,
        val strCategory: String,
        val strCreativeCommonsConfirmed: Any,
        val strDrinkAlternate: Any,
        val strImageSource: Any,
        val strMeal: String,
        val strMealThumb: String,
        val strSource: String,
        val strTags: Any,
        val strYoutube: String
    )


    data class RandomMealResponse(
        val meals: List<MealDetail>
    )

    data class Category(
        val idCategory: String,
        val strCategory: String,
        val strCategoryDescription: String,
        val strCategoryThumb: String
    )

    data class CategoryList(
        val categories: List<Category>
    )

//    data class Meal(
//        val dateModified: Any,
//        val idMeal: String,
//        val strArea: String,
//        val strCategory: String,
//        val strCreativeCommonsConfirmed: Any,
//        val strDrinkAlternate: Any,
//        val strImageSource: Any,
//        val strMeal: String,
//        val strMealThumb: String,
//        val strSource: String,
//        val strTags: String,
//        val strYoutube: String
//    )
//
    data class MList(
        val meals: List<MealDB>
    )

    data class MealsByCategory(
        val idMeal: String,
        val strMeal: String,
        val strMealThumb: String
    )

    data class MealsByCategoryList(
        val meals: List<MealsByCategory>
    )
