package com.projects.recipeapp.ui.auth.splash

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.projects.recipeapp.R
import com.projects.recipeapp.ui.recipe.RecipeActivity
import com.projects.recipeapp.databinding.FragmentSplashBinding
import com.projects.recipeapp.util.PreferenceHelper


class SplashFragment : Fragment() {
    private var _binding: FragmentSplashBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSplashBinding.inflate(inflater, container, false)

        binding.splashImageView.alpha = 0f
        binding.splashImageView.animate().setDuration(3000).alpha(1f)
            .withEndAction {

                if (PreferenceHelper.isLoggedOut(requireContext())) {
                    PreferenceHelper.setLoggedOut(requireContext(), false)
                    findNavController().navigate(R.id.action_splashFragment_to_checkNetworkFragment)
                } else if (PreferenceHelper.isLoggedIn(requireContext())) {
                    requireActivity().finish()
                    startActivity(Intent(requireContext(), RecipeActivity::class.java))
                } else {
                    findNavController().navigate(R.id.action_splashFragment_to_checkNetworkFragment)
                }
            }

        return binding.root
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}