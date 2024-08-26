package com.projects.recipeapp.ui.recipe

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.projects.recipeapp.R
import com.projects.recipeapp.databinding.ActivityRecipeBinding
import com.projects.recipeapp.details_and_favourite.FavoriteFragment
import com.projects.recipeapp.ui.recipe.home.HomeFragment
import com.projects.recipeapp.ui.recipe.search.SearchFragment

class RecipeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecipeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)

        binding = ActivityRecipeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navView: BottomNavigationView = binding.bottomNav

        val navController = findNavController(R.id.fragmentContainerView)

        navView.setupWithNavController(navController)
    }
}