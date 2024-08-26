package com.projects.recipeapp.ui.auth.login

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.projects.recipeapp.R
import com.projects.recipeapp.ui.recipe.RecipeActivity
import com.projects.recipeapp.databinding.FragmentLoginBinding
import com.projects.recipeapp.util.PreferenceHelper


class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.emailInputEditText.setOnFocusChangeListener { _, focused ->
            if (!focused) {
                binding.emailTextInputLayout.helperText = validEmail()
            }
        }

        binding.loginButton.setOnClickListener {
            val userEmail = binding.emailInputEditText.text.toString()
            val userPassword = binding.passwordInputEditText.text.toString()

            PreferenceHelper.getLoggedInUserEmailAndPassword(
                requireContext(),
                userEmail,
                userPassword
            )

            PreferenceHelper.setLoggedIn(requireContext(), true)
            PreferenceHelper.setLoggedOut(requireContext(), false)

            if (userEmail.isNotEmpty() && userPassword.isNotEmpty()) {

                val (savedUserEmail, savedUserPassword) = PreferenceHelper.getLoggedInUserEmailAndPassword(
                    requireContext()
                ) ?: Pair("", "")
                if (userEmail == savedUserEmail && userPassword == savedUserPassword) {
                    PreferenceHelper.setLoggedIn(requireContext(), true)
                    PreferenceHelper.setLoggedOut(requireContext(), false)
                    PreferenceHelper.getLoggedInUserEmailAndPassword(
                        requireContext(),
                        userEmail,
                        userPassword
                    )
                    Log.e(LOGIN_FRAGMENT, "User logged in with email: $userEmail ")
                    requireActivity().finish()
                    startActivity(Intent(requireContext(), RecipeActivity::class.java))
                } else {
                    Toast.makeText(
                        requireContext(),
                        getString(R.string.invalid_user), Toast.LENGTH_LONG
                    )
                        .show()
                }

            } else {
                Toast.makeText(
                    requireContext(),
                    getString(R.string.all_fields_must_be_filled), Toast.LENGTH_LONG
                )
                    .show()
            }

        }

        binding.forwardToRegister.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_registerFragment)
        }

    }

    private fun validEmail(): String? {
        if (!Patterns.EMAIL_ADDRESS.matcher(binding.emailInputEditText.text.toString()).matches()) {
            return getString(R.string.invalid_email_address)
        }
        return null
    }

    companion object {
        private const val LOGIN_FRAGMENT = "LoginFragment"

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}
