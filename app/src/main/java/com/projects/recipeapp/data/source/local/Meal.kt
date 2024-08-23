package com.projects.recipeapp.data.source.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName


@Entity(tableName = "meal_information" , primaryKeys = ["idMeal"])
data class MealDB (

    @SerializedName("idMeal"                      ) var idMeal                      : String? = null,
    @SerializedName("strMeal"                     ) var strMeal                     : String? = null,
    @SerializedName("strDrinkAlternate"           ) var strDrinkAlternate           : String? = null,
    @SerializedName("strCategory"                 ) var strCategory                 : String? = null,
    @SerializedName("strArea"                     ) var strArea                     : String? = null,
    @SerializedName("strInstructions"             ) var strInstructions             : String? = null,
    @SerializedName("strMealThumb"                ) var strMealThumb                : String? = null,
    @SerializedName("strTags"                     ) var strTags                     : String? = null,
    @SerializedName("strYoutube"                  ) var strYoutube                  : String? = null,
    @SerializedName("strSource"                   ) var strSource                   : String? = null,
    @SerializedName("strImageSource"              ) var strImageSource              : String? = null,
    @SerializedName("strCreativeCommonsConfirmed" ) var strCreativeCommonsConfirmed : String? = null,
    @SerializedName("dateModified"                ) var dateModified                : String? = null

)

data class MealList(
    @SerializedName("meals" ) var meals : ArrayList<MealDB> = arrayListOf()
)
