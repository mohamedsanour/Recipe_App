package com.projects.recipeapp.ui.auth.register

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.app.AlertDialog
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.projects.recipeapp.R
import com.projects.recipeapp.data.repository.UserRepository
import com.projects.recipeapp.data.source.local.UserDatabase
import com.projects.recipeapp.data.source.local.UserEntity
import com.projects.recipeapp.databinding.FragmentRegisterBinding
import com.projects.recipeapp.ui.auth.AuthViewModel
import com.projects.recipeapp.ui.auth.AuthViewModelFactory
import kotlinx.coroutines.launch

class RegisterFragment : Fragment() {
    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var editor: SharedPreferences.Editor


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val userDao = UserDatabase.getInstance(requireContext()).userDao()
        val repository by lazy { UserRepository(userDao) }
        val factory by lazy { AuthViewModelFactory(repository) }
        val authViewModel: AuthViewModel by viewModels { factory }


        lifecycleScope.launch {

            binding.emailEditText.setOnFocusChangeListener { _, focused ->
                if (!focused) {
                    binding.emailInputLayout.helperText = validEmail()
                }
            }
            binding.passwordEditText.setOnFocusChangeListener { _, focused ->
                if (!focused) {
                    binding.passwordInputLayout.helperText = validPassword()
                }
            }
            binding.usePhoneNumberInputEditText.setOnFocusChangeListener { _, focused ->
                if (!focused) {
                    binding.userPhoneNumberInputLayout.helperText = validPhone()
                }

            }


            binding.registerButton.setOnClickListener {
                val firstName = binding.userFirstNameInputEditText.text.toString()
                Log.e("TAG", "firstName: $firstName")
                val lastName = binding.userLastNameInputEditText.text.toString()
                val phone = binding.usePhoneNumberInputEditText.text.toString()
                val email = binding.emailEditText.text.toString()
                val password = binding.passwordEditText.text.toString()
                val user = UserEntity(
                    firstName = firstName,
                    lastName = lastName,
                    phoneNumber = phone,
                    email = email,
                    password = password
                )
                authViewModel.insetUser(user)
                binding.progressCircular.visibility = View.VISIBLE
                binding.registerButton.alpha = 0.5f

                showSuccessDialog()
                binding.progressCircular.visibility = View.GONE
                binding.registerButton.alpha = 1f

            }

        }

        binding.backToLogin.setOnClickListener {
            findNavController().navigate(R.id.action_registerFragment_to_loginFragment)
        }

    }

    private fun showSuccessDialog() {
        val dialogView =
            LayoutInflater.from(requireContext()).inflate(R.layout.dialog_success_register, null)
        val dialogBuilder = AlertDialog.Builder(requireContext())
            .setView(dialogView)
            .create()

        dialogView.findViewById<ImageButton>(R.id.dialog_button).setOnClickListener {
            dialogBuilder.dismiss()
            findNavController().navigate(R.id.action_registerFragment_to_loginFragment)
        }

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


    override fun onPause() {
        super.onPause()
        val firstName = binding.userFirstNameInputEditText.text.toString()
        val lastName = binding.userLastNameInputEditText.text.toString()
        val phone = binding.usePhoneNumberInputEditText.text.toString()
        val email = binding.emailEditText.text.toString()
        val password = binding.passwordEditText.text.toString()

        sharedPreferences = requireContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        editor = sharedPreferences.edit()
        editor.putString(FIRST_NAME, firstName)
        editor.putString(LAST_NAME, lastName)
        editor.putString(PHONE, phone)
        editor.putString(EMAIL, email)
        editor.putString(PASSWORD, password)
        editor.apply()

    }

    private fun validPhone(): String? {
        return if (binding.usePhoneNumberInputEditText.text.toString().length != 11) {
            "Phone must be 11 digits"
        } else {
            null
        }

    }

    private fun validEmail(): String? {
        if (!Patterns.EMAIL_ADDRESS.matcher(binding.emailEditText.text.toString()).matches()) {
            return "Invalid Email Address!"
        }
        return null
    }

    private fun validPassword(): String? {
        val passwordText = binding.passwordEditText.text.toString()
        return if (passwordText.length < 8) {
            "Minimum at least 8 characters"
        } else if (!passwordText.matches(".*[A-Z].*".toRegex())) {
            "Must contain one uppercase character"
        } else if (!passwordText.matches(".*[a-z].*".toRegex())) {
            "Must contain one lowercase character"
        } else if (!passwordText.matches(".*[@#$%^&].*".toRegex())) {
            "Must contain one special character (@#$%^&)"
        } else {
            null
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null

    }

    companion object {
        private const val PREF_NAME = "user_prefs"
        private const val FIRST_NAME = "user_first_name"
        private const val LAST_NAME = "user_last_name"
        private const val PHONE = "user_phone"
        private const val EMAIL = "user_email"
        private const val PASSWORD = "user_password"
    }
}