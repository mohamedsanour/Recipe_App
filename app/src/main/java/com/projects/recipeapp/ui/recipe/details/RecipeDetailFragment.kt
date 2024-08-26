package com.projects.recipeapp.ui.recipe.details


import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.projects.recipeapp.R
import com.projects.recipeapp.data.repository.MainRepository
import com.projects.recipeapp.data.source.local.RoomModule
import com.projects.recipeapp.databinding.FragmentRecipeDetailBinding

class RecipeDetailFragment : Fragment() { //Mohammed
    private lateinit var binding: FragmentRecipeDetailBinding
    private lateinit var detailsViewModel: DetailsViewModel
    private val args: RecipeDetailFragmentArgs by navArgs()

    override fun onCreate(savedInstanceState: Bundle?) { // Mohammed
        super.onCreate(savedInstanceState)
        val dataDao = RoomModule.getDatabase(requireContext()).dao()
        val repository = MainRepository(dataDao)
        val factory = DetailsViewModelFactory(repository)
        detailsViewModel = ViewModelProvider(this, factory)[DetailsViewModel::class.java]

    }

    override fun onCreateView( //Mohammed
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentRecipeDetailBinding.inflate(inflater, container, false) //Mohammed
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recipeId = args.recipeId
        detailsViewModel.getRecipeDetailsById(recipeId)

        // Update the button based on the favourite status
        detailsViewModel.isFavourite.observe(viewLifecycleOwner) { isFav ->
            binding.addToFavouriteButton.setImageResource(
                if (isFav) R.drawable.ic_saved else R.drawable.ic_baseline_save_24
            )
        }

        binding.addToFavouriteButton.setOnClickListener {
            val currentFavState = detailsViewModel.isFavourite.value ?: false
            if (currentFavState) {
                detailsViewModel.removeRecipeFromFavorites()
                Toast.makeText(requireContext(), "Meal removed from favorites", Toast.LENGTH_SHORT)
                    .show()
            } else {
                detailsViewModel.addRecipeToFavorites()
                Toast.makeText(requireContext(), "Meal added to favorites", Toast.LENGTH_SHORT)
                    .show()
            }
        }

        observeGetRecipeById()
    }


    private fun observeGetRecipeById() {
        detailsViewModel.observeGetRecipeByIdLiveData().observe(viewLifecycleOwner) { value ->
            Glide.with(this)
                .load(value.strMealThumb)
                .into(binding.mealImageView)
            binding.category.text = value.strCategory
            binding.area.text = value.strArea
            binding.tvContent.text = value.strInstructions
            binding.collapsingToolbar.title = value.strMeal
            binding.indicatorProgressBar.isVisible = false
            binding.youtubeImage.setOnClickListener {
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(value.strYoutube)))
            }
        }
    }
}