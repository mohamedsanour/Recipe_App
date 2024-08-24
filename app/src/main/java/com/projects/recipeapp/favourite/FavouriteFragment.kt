package com.projects.recipeapp.favourite

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.projects.recipeapp.data.source.local.MealDB
import com.projects.recipeapp.data.source.local.MealList
import com.projects.recipeapp.databinding.FragmentFavoriteBinding
import com.projects.recipeapp.details.DetailsViewModel

class FavouriteFragment : Fragment() {

    private lateinit var myAdapter: FavouriteRecyclerviewAdapter
    private lateinit var detailsViewModel: DetailsViewModel
    lateinit var binding: FragmentFavoriteBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        detailsViewModel = ViewModelProvider(this).get(DetailsViewModel::class.java)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentFavoriteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        myAdapter = FavouriteRecyclerviewAdapter(emptyList())
        binding.favouriteRecyclerView.apply {
            layoutManager = GridLayoutManager(context, 2, GridLayoutManager.VERTICAL, false)
            adapter = myAdapter
        }

        detailsViewModel.favourite.observe(viewLifecycleOwner) { meals ->

            if (meals != null) {
                myAdapter.updateList(meals)
            }

        }
    }
}