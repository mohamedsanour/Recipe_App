package com.projects.recipeapp.details_and_favourite

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.google.android.material.snackbar.Snackbar
import com.projects.android8.myApp.data.source.remote.model.Recipe
import com.projects.recipeapp.R
import com.projects.recipeapp.databinding.FragmentRecipeDetailBinding

class RecipeDetailFragment : Fragment() {
    private var _binding: FragmentRecipeDetailBinding? = null
    private val binding get() = _binding!!
    private lateinit var detailsViewModel: DetailsViewModel
    private var mealId = ""
    private var mealStr = ""
    private var mealThumb = ""
    private var ytUrl = ""
    private lateinit var dtMeal: Recipe.MealDetail

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentRecipeDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize ViewModel
        detailsViewModel = ViewModelProvider(this).get(DetailsViewModel::class.java)

        showLoading()
        getMealInfoFromArguments()
        setUpViewWithMealInformation()
        setFloatingButtonStatues()

        detailsViewModel.getMealById(mealId)

        detailsViewModel.observeMealDetail().observe(viewLifecycleOwner, Observer { t ->
            t?.let {
                setTextsInViews(it[0])
                stopLoading()
            }
        })

        binding.youtubeImage.setOnClickListener {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(ytUrl)))
        }

        binding.addToFavouriteButton.setOnClickListener {
            if (isMealSavedInDatabase()) {
                deleteMeal()
                binding.addToFavouriteButton.setImageResource(R.drawable.ic_favourite)
                Snackbar.make(
                    requireView(),
                    "Meal was deleted",
                    Snackbar.LENGTH_SHORT
                ).show()
            } else {
                saveMeal()
                binding.addToFavouriteButton.setImageResource(R.drawable.ic_saved)
                Snackbar.make(
                    requireView(),
                    "Meal saved",
                    Snackbar.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun deleteMeal() {
        detailsViewModel.deleteMealById(mealId)
    }

    private fun setFloatingButtonStatues() {
        if (isMealSavedInDatabase()) {
            binding.addToFavouriteButton.setImageResource(R.drawable.ic_saved)
        } else {
            binding.addToFavouriteButton.setImageResource(R.drawable.ic_favourite)
        }
    }

    private fun isMealSavedInDatabase(): Boolean {
        return detailsViewModel.isMealSavedInDatabase(mealId)
    }

    private fun saveMeal() {
        val meal = Recipe.MealDB(
            dtMeal.idMeal.toInt(),
            dtMeal.strMeal,
            dtMeal.strArea,
            dtMeal.strCategory,
            dtMeal.strInstructions,
            dtMeal.strMealThumb,
            dtMeal.strYoutube
        )

        detailsViewModel.insertMeal(meal)
    }

    private fun showLoading() {
        binding.indicatorProgressBar.visibility = View.VISIBLE
        binding.addToFavouriteButton.visibility = View.GONE
        binding.youtubeImage.visibility = View.INVISIBLE
    }

    private fun stopLoading() {
        binding.indicatorProgressBar.visibility = View.INVISIBLE
        binding.addToFavouriteButton.visibility = View.VISIBLE
        binding.youtubeImage.visibility = View.VISIBLE
    }

    private fun setTextsInViews(meal: Recipe.MealDetail) {
        this.dtMeal = meal
        ytUrl = meal.strYoutube
        binding.apply {
            instructionTextView.text = "- Instructions : "
            tvContent.text = meal.strInstructions
            linerLayout.visibility = View.VISIBLE
            instructionTextView.visibility = View.VISIBLE
            tvContent.visibility = View.VISIBLE
            youtubeImage.visibility = View.VISIBLE
        }
    }

    private fun setUpViewWithMealInformation() {
        binding.apply {
            collapsingToolbar.title = mealStr
            Glide.with(this@RecipeDetailFragment)
                .load(mealThumb)
                .into(mealImageView)
        }
    }

    private fun getMealInfoFromArguments() {
        arguments?.let {
            mealId = it.getString(MEAL_ID) ?: ""
            mealStr = it.getString(MEAL_STR) ?: ""
            mealThumb = it.getString(MEAL_THUMB) ?: ""
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        const val MEAL_ID = "MEAL_ID"
        const val MEAL_STR = "MEAL_STR"
        const val MEAL_THUMB = "MEAL_THUMB"

        fun newInstance(mealId: String, mealStr: String, mealThumb: String): RecipeDetailFragment {
            val fragment = RecipeDetailFragment()
            val args = Bundle().apply {
                putString(MEAL_ID, mealId)
                putString(MEAL_STR, mealStr)
                putString(MEAL_THUMB, mealThumb)
            }
            fragment.arguments = args
            return fragment
        }
    }
}
