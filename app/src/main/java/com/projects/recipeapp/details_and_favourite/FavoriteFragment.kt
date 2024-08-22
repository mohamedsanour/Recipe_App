package com.projects.recipeapp.details_and_favourite

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider

import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.RecyclerView

import com.google.android.material.snackbar.Snackbar
import com.projects.android8.myApp.data.source.remote.model.Recipe
import com.projects.recipeapp.R
import com.projects.recipeapp.data.home.HomeFragment.Companion.MEAL_ID
import com.projects.recipeapp.data.home.HomeFragment.Companion.MEAL_STR
import com.projects.recipeapp.data.home.HomeFragment.Companion.MEAL_THUMB
import com.projects.recipeapp.databinding.FragmentFavoriteBinding


class FavouriteFragment : Fragment() {
    lateinit var recView:RecyclerView
    lateinit var fBinding:FragmentFavoriteBinding
    private lateinit var myAdapter: FavoriteMealsRecyclerAdapter
    private lateinit var detailsViewModel: DetailsViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        myAdapter = FavoriteMealsRecyclerAdapter()
        detailsViewModel = ViewModelProvider(this)[DetailsViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        fBinding = FragmentFavoriteBinding.inflate(inflater,container,false)
        return fBinding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        prepareRecyclerView(view)
        onFavoriteMealClick()
        onFavoriteLongMealClick()


        detailsViewModel.observeSaveMeal().observe(viewLifecycleOwner, Observer { mealList ->
      
            if (mealList != null) {
                myAdapter.setFavoriteMealsList(mealList)
         
                if (mealList.isEmpty()) {
                    fBinding.tvFavEmpty.visibility = View.VISIBLE
                } else {
                    fBinding.tvFavEmpty.visibility = View.GONE
                }
            } else {
                myAdapter.setFavoriteMealsList(emptyList())
                fBinding.tvFavEmpty.visibility = View.VISIBLE
            }
        })


        val itemTouchHelper = object : ItemTouchHelper.SimpleCallback(
            ItemTouchHelper.UP or ItemTouchHelper.DOWN,
            ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ){
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                return true
            }

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.adapterPosition
                val favoriteMeal = myAdapter.getMelaByPosition(position)
                detailsViewModel.deleteMeal(favoriteMeal)
                showDeleteSnackBar(favoriteMeal)
            }
        }

        ItemTouchHelper(itemTouchHelper).attachToRecyclerView(recView)

    }

    private fun showDeleteSnackBar(favoriteMeal: Recipe.MealDB) {
        Snackbar.make(requireView(),"Meal was deleted",Snackbar.LENGTH_LONG).apply {
            setAction("undo",View.OnClickListener {
                detailsViewModel.insertMeal(favoriteMeal)
            }).show()
        }
    }



    private fun prepareRecyclerView(v:View) {
        recView =v.findViewById<RecyclerView>(R.id.fav_rec_view)
        recView.adapter = myAdapter
        recView.layoutManager = GridLayoutManager(context,2,GridLayoutManager.VERTICAL,false)
    }

    private fun onFavoriteMealClick(){
        myAdapter.setOnFavoriteMealClickListener(object : FavoriteMealsRecyclerAdapter.OnFavoriteClickListener{
            override fun onFavoriteClick(meal: Recipe.MealDB) {
                val intent = Intent(context, RecipeDetailFragment::class.java)
                intent.putExtra(MEAL_ID,meal.mealId.toString())
                intent.putExtra(MEAL_STR,meal.mealName)
                intent.putExtra(MEAL_THUMB,meal.mealThumb)
                startActivity(intent)
            }

        })
    }

    private fun onFavoriteLongMealClick() {
        myAdapter.setOnFavoriteLongClickListener(object : FavoriteMealsRecyclerAdapter.OnFavoriteLongClickListener{
            override fun onFavoriteLongCLick(meal: Recipe.MealDB) {
                detailsViewModel.getMealByIdBottomSheet(meal.mealId.toString())
            }

        })
    }


}