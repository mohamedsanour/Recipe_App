package com.projects.recipeapp.ui.auth.login

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.projects.recipeapp.R
import com.projects.recipeapp.RecipeActivity
import com.projects.recipeapp.data.repository.UserRepository
import com.projects.recipeapp.data.source.local.UserDatabase
import com.projects.recipeapp.databinding.FragmentLoginBinding
import com.projects.recipeapp.ui.auth.AuthViewModel
import com.projects.recipeapp.ui.auth.AuthViewModelFactory


class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var editor: SharedPreferences.Editor


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        sharedPreferences = requireActivity().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        editor = sharedPreferences.edit()

        val userDao = UserDatabase.getInstance(requireContext()).userDao()
        val repository by lazy { UserRepository(userDao) }
        val factory by lazy { AuthViewModelFactory(repository) }
        val authViewModel: AuthViewModel by viewModels { factory }

        binding.emailInputEditText.setOnFocusChangeListener { _, focused ->
            if (!focused) {
                binding.emailTextInputLayout.helperText = validEmail()
            }
        }
        binding.emailInputEditText.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun afterTextChanged(p0: Editable?) {
                if (validEmail() != null) {
                    binding.emailTextInputLayout.setEndIconTintList(ColorStateList.valueOf(Color.TRANSPARENT))
                } else {
                    binding.emailTextInputLayout.setEndIconTintList(ColorStateList.valueOf(Color.GREEN))
                }
            }
        })
        binding.loginButton.setOnClickListener {
            if (!binding.loginButton.isEnabled) attemptLogin()
            val userEmail = binding.emailInputEditText.text.toString()
            val userPassword = binding.passwordInputEditText.text.toString()
            authViewModel.findUser(userEmail, userPassword)
                .observe(viewLifecycleOwner) { user ->
                    if (user != null) {
                        editor.putBoolean(IS_LOGGING, true)
                        editor.apply()
                        requireActivity().finish()
                        startActivity(Intent(requireContext(), RecipeActivity::class.java))
                    } else {
                        Toast.makeText(requireContext(), "INVALID USER", Toast.LENGTH_LONG).show()
                    }
                }
        }


        binding.forwardToRegister.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_registerFragment)
        }

    }

    private fun attemptLogin() {
        val email = binding.emailInputEditText.text.toString()
        val password = binding.passwordInputEditText.text.toString()
        if (email.isEmpty() || password.isEmpty()) {
            binding.loginButton.isEnabled = false
            Toast.makeText(requireContext(), "All fields must be filled", Toast.LENGTH_LONG).show()
            return
        } else {
            binding.loginButton.isEnabled = true
        }


    }

    private fun validEmail(): String? {
        if (!Patterns.EMAIL_ADDRESS.matcher(binding.emailInputEditText.text.toString()).matches()) {
            return "Invalid Email Address!"
        }
        return null
    }

    override fun onPause() {
        super.onPause()
        sharedPreferences = requireContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        editor = sharedPreferences.edit()
        editor.putBoolean(IS_LOGGING, false)
        editor.putInt(USER_ID, id)
        editor.apply()
    }

    companion object {
        private const val PREF_NAME = "user_prefs"
        private const val IS_LOGGING = "isLoggingIn"
        private const val USER_ID = "user_id"

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}