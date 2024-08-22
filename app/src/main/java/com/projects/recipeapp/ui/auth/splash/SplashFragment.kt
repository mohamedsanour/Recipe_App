package com.projects.recipeapp.ui.auth.splash

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.projects.recipeapp.R
import com.projects.recipeapp.RecipeActivity
import com.projects.recipeapp.databinding.FragmentSplashBinding


class SplashFragment : Fragment() {
    private var _binding: FragmentSplashBinding? = null
    private val binding get() = _binding!!

    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var editor: SharedPreferences.Editor

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSplashBinding.inflate(inflater, container, false)

        binding.splashImageView.alpha = 0f
        binding.splashImageView.animate().setDuration(3000).alpha(1f)
            .withEndAction {
                sharedPreferences =
                    requireActivity().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
                editor = sharedPreferences.edit()
                val loggingStatus = sharedPreferences.getBoolean(IS_LOGGING, false)

                if (loggingStatus) {
                    requireActivity().finish()
                    startActivity(Intent(requireContext(), RecipeActivity::class.java))
                } else {
                    findNavController().navigate(R.id.action_splashFragment_to_loginFragment)
                }
            }


        return binding.root
    }



    companion object {
        private const val PREF_NAME = "user_prefs"
        private const val IS_LOGGING = "isLoggingIn"
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}