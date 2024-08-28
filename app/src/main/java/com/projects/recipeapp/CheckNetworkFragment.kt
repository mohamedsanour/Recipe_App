package com.projects.recipeapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.projects.recipeapp.databinding.FragmentCheckNetworkBinding
import com.projects.recipeapp.util.NetworkUtil.isConnectedToInternet
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch


class CheckNetworkFragment : Fragment() {
    private var _binding: FragmentCheckNetworkBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCheckNetworkBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        checkInternetConnection()

        binding.retryTextView.setOnClickListener {
            lifecycleScope.launch {
                binding.progressBar.isVisible = true
                delay(500)
                checkInternetConnection()
                binding.progressBar.isVisible = false
            }
        }
    }

    private fun checkInternetConnection() {
        if (isConnectedToInternet(requireContext())) {

            this@CheckNetworkFragment.findNavController()
                .navigate(R.id.action_checkNetworkFragment_to_loginFragment)
        } else {
            Toast.makeText(requireContext(), "No Internet Connection", Toast.LENGTH_SHORT).show()
        }
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}
