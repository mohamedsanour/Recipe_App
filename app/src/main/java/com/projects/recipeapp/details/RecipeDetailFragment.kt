package com.projects.recipeapp.details


import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.projects.recipeapp.R
import com.projects.recipeapp.databinding.FragmentRecipeDetailBinding

class RecipeDetailFragment : Fragment() { //Mohammed
    private lateinit var binding: FragmentRecipeDetailBinding
    private lateinit var detailsViewModel: DetailsViewModel

    override fun onCreate(savedInstanceState: Bundle?) { // Mohammed
        super.onCreate(savedInstanceState)
        detailsViewModel = ViewModelProvider(this)[DetailsViewModel::class.java]
    }


    override fun onCreateView( //Mohammed
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentRecipeDetailBinding.inflate(inflater, container, false) //Mohammed
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) { //Mohammed
        super.onViewCreated(view, savedInstanceState)
        val recipeId = "52770"
        detailsViewModel.getRecipeDetailsById(recipeId)
        binding.youtubeImage.setOnClickListener {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("https://www.youtube.com/watch?v=1IszT_guI08") //Mohammed
                )
            )
        }

        var isFavourite = true //Mohammed
        binding.addToFavouriteButton.setOnClickListener {
            isFavourite = !isFavourite
            if (isFavourite) {
                detailsViewModel.addRecipeToFavorites()
                binding.addToFavouriteButton.setImageResource(R.drawable.ic_saved)
                Toast.makeText(requireContext(), "Meal added to favorites", Toast.LENGTH_SHORT).show()
            } else {
                detailsViewModel.removeRecipeFromFavorites()
                binding.addToFavouriteButton.setImageResource(R.drawable.ic_baseline_save_24)
                Toast.makeText(requireContext(), "Meal removed from favorites", Toast.LENGTH_SHORT).show()
            }
        }

        fun observerGetRecipeById() { //Mohammed
            detailsViewModel.observeGetRecipeByIdLiveData().observe(viewLifecycleOwner) { value ->
                Glide.with(this)
                    .load(value.strMealThumb)
                    .into(binding.mealImageView)
                binding.category.text = value.strCategory
                binding.area.text = value.strArea
                binding.tvContent.text = value.strInstructions
                binding.collapsingToolbar.title = value.strMeal
                binding.indicatorProgressBar.isVisible= false
            }
        }
        observerGetRecipeById()

    }
}