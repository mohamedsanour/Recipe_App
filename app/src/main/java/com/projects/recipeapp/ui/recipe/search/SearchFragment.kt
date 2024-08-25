package com.projects.recipeapp.ui.recipe.search

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.projects.recipeapp.databinding.FragmentSearchBinding

class SearchFragment : Fragment() {
    private lateinit var myAdapter: MealRecyclerAdapter
    private lateinit var binding: FragmentSearchBinding
    private val searchViewModel: SearchViewModel by viewModels()
    private lateinit var mealId : String
    private lateinit var mealStr :String
    private lateinit var mealThumb : String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        myAdapter = MealRecyclerAdapter()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSearchBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.iconBack.setOnClickListener {
            findNavController().navigateUp()
        }
        onSearchClick()
        observeSearchLiveData()
    }

    private fun onSearchClick() {
        binding.icSearch.setOnClickListener {
            searchViewModel.searchMealDetail(binding.edSearch.text.toString())
        }
    }

    private fun observeSearchLiveData() {
        searchViewModel.observeSearchLiveData()
            .observe(viewLifecycleOwner
            ) { t ->
                if (t == null) {
                    Toast.makeText(context, "No such a meal", Toast.LENGTH_SHORT).show()
                } else {
                    val meal = t.meals.firstOrNull()
                    binding.apply {

                        mealId = meal?.idMeal ?: ""
                        mealStr = meal?.strMeal ?: ""
                        mealThumb = meal?.strMealThumb ?: ""

                        Glide.with(requireContext().applicationContext)
                            .load(meal?.strMealThumb)
                            .into(imgSearchedMeal)

                        tvSearchedMeal.text = meal?.strMeal
                        searchedMealCard.visibility = View.VISIBLE
                    }
                }
            }
    }


}
