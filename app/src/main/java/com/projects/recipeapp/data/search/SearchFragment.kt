package com.projects.recipeapp.data.search

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.projects.android8.myApp.data.source.remote.model.MealDetail
import com.projects.android8.myApp.data.source.remote.model.RandomMealResponse
import com.projects.recipeapp.databinding.FragmentSearchBinding

class SearchFragment : Fragment() {
    private lateinit var myAdapter: MealRecyclerAdapter
    private lateinit var binding: FragmentSearchBinding
    private lateinit var searchMvvm: SearchViewModel
    private var mealId = ""
    private var mealStr = ""
    private var mealThub = ""


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        myAdapter = MealRecyclerAdapter()
        searchMvvm = ViewModelProvider(this)[SearchViewModel::class.java]


    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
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
            searchMvvm.searchMealDetail(binding.edSearch.text.toString(), context)

        }
    }

    private fun observeSearchLiveData() {
        searchMvvm.observeSearchLiveData()
            .observe(viewLifecycleOwner, object : Observer<RandomMealResponse> {
                override fun onChanged(t: RandomMealResponse) {
                    if (t == null) {
                        Toast.makeText(context, "No such a meal", Toast.LENGTH_SHORT).show()
                    } else {
                        var meal = t.meals.firstOrNull()
                        binding.apply {

                            mealId = meal?.idMeal?:""
                            mealStr = meal?.strMeal?:""
                            mealThub = meal?.strMealThumb?:""

                            Glide.with(context!!.applicationContext)
                                .load(meal?.strMealThumb)
                                .into(imgSearchedMeal)

                            tvSearchedMeal.text = meal?.strMeal
                            searchedMealCard.visibility = View.VISIBLE
                        }
                    }
                }
            })
    }
    companion object{
        const val MEAL_ID=".search.fragments.idMeal"
        const val MEAL_NAME=".nameMeal"
        const val MEAL_THUMB="thumbMeal"
        const val CATEGORY_NAME=".categoryName"
        const val MEAL_STR="strMeal"
        const val MEAL_AREA="strArea"

    }

}
