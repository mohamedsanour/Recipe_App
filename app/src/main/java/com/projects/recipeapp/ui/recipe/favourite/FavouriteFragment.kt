package com.projects.recipeapp.ui.recipe.favourite

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.projects.recipeapp.data.repository.MainRepository
import com.projects.recipeapp.data.source.local.RoomModule
import com.projects.recipeapp.databinding.FragmentFavoriteBinding
import com.projects.recipeapp.ui.recipe.details.DetailsViewModel
import com.projects.recipeapp.ui.recipe.details.DetailsViewModelFactory

class FavouriteFragment : Fragment() {

    private lateinit var myAdapter: FavouriteRecyclerviewAdapter
    private lateinit var detailsViewModel: DetailsViewModel
    private lateinit var binding: FragmentFavoriteBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dataDao = RoomModule.getDatabase(requireContext()).dao()
        val repository = MainRepository(dataDao)
        val factory = DetailsViewModelFactory(repository)
        detailsViewModel = ViewModelProvider(this, factory)[DetailsViewModel::class.java]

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
            adapter = myAdapter
        }

        detailsViewModel.observeSaveMeal().observe(viewLifecycleOwner) { meals ->
            myAdapter.updateList(meals)
            if (meals.isEmpty()) {
                binding.favoutieEmptyTextView.visibility = View.VISIBLE
            } else {
                binding.favoutieEmptyTextView.visibility = View.GONE
            }
        }

        }
    }
}
