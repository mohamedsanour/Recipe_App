package com.projects.recipeapp.data.source.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import com.google.gson.annotations.SerializedName

@Entity(tableName = "meal_information", primaryKeys = ["idMeal"]) //Mohammed
data class MealDB( //Mohammed
    @SerializedName("idMeal") @ColumnInfo(name = "idMeal") var idMeal: String, //Mohammed
    @SerializedName("strMeal") @ColumnInfo(name = "strMeal") var strMeal: String? = null, //Mohammed
    @SerializedName("strDrinkAlternate") @ColumnInfo(name = "strDrinkAlternate") var strDrinkAlternate: String? = null, //Mohammed
    @SerializedName("strCategory") @ColumnInfo(name = "strCategory") var strCategory: String? = null, //Mohammed
    @SerializedName("strArea") @ColumnInfo(name = "strArea") var strArea: String? = null, //Mohammed
    @SerializedName("strInstructions") @ColumnInfo(name = "strInstructions") var strInstructions: String? = null, //Mohammed
    @SerializedName("strMealThumb") @ColumnInfo(name = "strMealThumb") var strMealThumb: String? = null, //Mohammed
    @SerializedName("strTags") @ColumnInfo(name = "strTags") var strTags: String? = null, //Mohammed
    @SerializedName("strYoutube") @ColumnInfo(name = "strYoutube") var strYoutube: String? = null, //Mohammed
    @SerializedName("strSource") @ColumnInfo(name = "strSource") var strSource: String? = null, //Mohammed
    @SerializedName("strImageSource") @ColumnInfo(name = "strImageSource") var strImageSource: String? = null, //Mohammed
    @SerializedName("strCreativeCommonsConfirmed") @ColumnInfo(name = "strCreativeCommonsConfirmed") var strCreativeCommonsConfirmed: String? = null, //Mohammed
    @SerializedName("dateModified") @ColumnInfo(name = "dateModified") var dateModified: String? = null //Mohammed
)

data class MealList( //Mohammed
    @SerializedName("meals") @ColumnInfo(name = "meals") var meals: ArrayList<MealDB> = arrayListOf()
)
