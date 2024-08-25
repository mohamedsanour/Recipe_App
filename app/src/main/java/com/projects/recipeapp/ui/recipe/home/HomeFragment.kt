package com.projects.recipeapp.ui.recipe.home

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import android.widget.PopupMenu
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.projects.android8.myApp.data.source.remote.model.MealsByCategory
import com.google.android.material.button.MaterialButton
import com.projects.android8.myApp.data.source.remote.model.Meal
import com.projects.android8.myApp.data.source.remote.model.MealsByCategoryList
import com.projects.recipeapp.AuthActivity
import com.projects.recipeapp.R
import com.projects.recipeapp.data.repository.UserRepository
import com.projects.recipeapp.data.source.local.RoomDB
import com.projects.recipeapp.databinding.FragmentHomeBinding
import com.projects.recipeapp.ui.auth.AuthViewModel
import com.projects.recipeapp.ui.auth.AuthViewModelFactory
import com.projects.recipeapp.util.PreferenceHelper
import kotlinx.coroutines.launch


class HomeFragment : Fragment()  {
    private lateinit var binding : FragmentHomeBinding
    private val homeViewModel : HomeViewModel by viewModels()
    private lateinit var popularItemsAdapter: MostPopularAdapter
    private lateinit var categoriesAdapter : CategoriesAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        popularItemsAdapter = MostPopularAdapter()
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding =FragmentHomeBinding.inflate(inflater,container,false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize AuthViewModel
        val userDao = RoomDB.getInstance(requireContext()).userDao()
        val repository by lazy { UserRepository(userDao) }
        val factory by lazy { AuthViewModelFactory(repository) }
        val authViewModel: AuthViewModel by viewModels { factory }

        // check if user is logged in and get his name by email and password
        val (email, password) = PreferenceHelper.getLoggedInUserEmailAndPassword(
            requireContext()
        ) ?: Pair("", "")
        if (email != null && password != null) {
            lifecycleScope.launch {
                val user = authViewModel.findUser(email, password)
                user.observe(viewLifecycleOwner) {
                    binding.firstNameDisplayTextView.text = it[0]?.firstName
                }
            }
        }

        //show popup menu
        binding.menuButton.setOnClickListener {
            showMenu(it)
        }

        preparePopularItemRecyclerView()

        homeViewModel.getRandomMeal()
        observerRandomMeal()
        onRandomMealClick()

        homeViewModel.getPopularItems()
        observePopularItemsLiveData()
        onPopularItemClick()

        prepareCategoriesRecyclerView()
        homeViewModel.getCategories()
        observeCategoriesLiveData()

        binding.searchNavButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_searchFragment)
        }
    }

        binding.favoriteNavButton.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_favoriteFragment)
        }

    private fun onRandomMealClick() {
        binding.imgRandomMeal.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_recipeDetailFragment)
        }
    }

    private fun prepareCategoriesRecyclerView() {
        categoriesAdapter = CategoriesAdapter()
        binding.recRecyclerView.apply {
            adapter = categoriesAdapter
        }
    }

    private fun observeCategoriesLiveData() {
        homeViewModel.observeCategoriesLiveData().observe(viewLifecycleOwner) { categories ->
            categoriesAdapter.setCategoriesList(categories)
        }
    }

    private fun onPopularItemClick() {
        popularItemsAdapter.setCommunicator(object : MostPopularAdapter.Communicator {
            override fun onItemClick(meal: MealsByCategory) {
                Toast.makeText(context,"id = ${meal.idMeal}",Toast.LENGTH_SHORT).show()
                findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToRecipeDetailFragment(meal.idMeal))
            }
        })
    }

    private fun preparePopularItemRecyclerView() {
        binding.recViewMealsPopular.apply {
            adapter = popularItemsAdapter
        }
    }

    private fun observePopularItemsLiveData() {
        homeViewModel.observePopularItemsLiveData().observe(viewLifecycleOwner) { mealList ->
            popularItemsAdapter.setMeals(mealsList = mealList as MealsByCategoryList)
        }
    }
    private fun observerRandomMeal() {
        homeViewModel.observeRandomMealLivedata().observe(viewLifecycleOwner
        ) { value ->
            Glide.with(this@HomeFragment)
                .load(value.strMealThumb)
                .into(binding.imgRandomMeal)
        }
    }

    private fun showMenu(view: View) {
        val popupMenu = PopupMenu(requireContext(), view)
        val inflater: MenuInflater = popupMenu.menuInflater
        inflater.inflate(R.menu.popup_menu, popupMenu.menu)
        popupMenu.setOnMenuItemClickListener { item: MenuItem ->
            when (item.itemId) {
                R.id.item_about_creator -> {
                    findNavController().navigate(R.id.action_homeFragment_to_aboutFragment)
                    true
                }

                R.id.item_log_out -> {
                    logoutDialog()
                    PreferenceHelper.clear(requireContext())
                    true
                }

                else -> false
            }
        }
        popupMenu.show()
    }

    private fun logoutDialog() {
        val dialogView =
            LayoutInflater.from(requireContext()).inflate(R.layout.dialog_logout, null)
        val dialogBuilder = AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .create()

        dialogView.findViewById<MaterialButton>(R.id.cancel_button).setOnClickListener {
            dialogBuilder.dismiss()
        }
        dialogView.findViewById<MaterialButton>(R.id.log_out_button).setOnClickListener {
            dialogBuilder.dismiss()
            PreferenceHelper.setLoggedIn(requireContext(), false)
            PreferenceHelper.setLoggedOut(requireContext(), true)
            Log.e("HomeFragment", "User is logged out")
            requireActivity().finish()
            startActivity(Intent(requireContext(), AuthActivity::class.java))

        }

        dialogBuilder.setCanceledOnTouchOutside(false)

        dialogBuilder.setOnShowListener {
            val dialogWindow = dialogBuilder.window
            dialogWindow?.let {
                val fadeIn = ObjectAnimator.ofFloat(dialogView, "alpha", 0f, 1f)
                fadeIn.duration = 500

                val scaleX = ObjectAnimator.ofFloat(dialogView, "scaleX", 0.7f, 1f)
                scaleX.duration = 500

                val scaleY = ObjectAnimator.ofFloat(dialogView, "scaleY", 0.7f, 1f)
                scaleY.duration = 500

                val animatorSet = AnimatorSet()
                animatorSet.playTogether(fadeIn, scaleX, scaleY)
                animatorSet.start()
            }
        }
        dialogBuilder.show()
    }


}