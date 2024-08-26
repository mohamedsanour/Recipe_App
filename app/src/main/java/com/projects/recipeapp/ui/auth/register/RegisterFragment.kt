package com.projects.recipeapp.ui.auth.register

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.app.AlertDialog
import android.os.Bundle
import android.util.Log
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.projects.recipeapp.R
import com.projects.recipeapp.data.repository.UserRepository
import com.projects.recipeapp.data.source.local.RoomDB
import com.projects.recipeapp.data.source.local.UserEntity
import com.projects.recipeapp.databinding.FragmentRegisterBinding
import com.projects.recipeapp.ui.auth.viewModel.AuthViewModel
import com.projects.recipeapp.ui.auth.viewModel.AuthViewModelFactory
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class RegisterFragment : Fragment() {
    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    private lateinit var firstName: String
    private lateinit var lastName: String
    private lateinit var phone: String
    private lateinit var email: String
    private lateinit var password: String

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //Initialize AuthViewModel
        val userDao = RoomDB.getInstance(requireContext()).userDao()
        val repository by lazy { UserRepository(userDao) }
        val factory by lazy { AuthViewModelFactory(repository) }
        val authViewModel: AuthViewModel by viewModels { factory }


        lifecycleScope.launch {

            fun isFormValid(): Boolean {
                val isEmailValid = validEmail() == null
                val isPasswordValid = validPassword() == null
                val isPhoneValid = validPhone() == null

                binding.emailInputLayout.helperText = validEmail()
                binding.passwordInputLayout.helperText = validPassword()
                binding.userPhoneNumberInputLayout.helperText = validPhone()

                return isEmailValid && isPasswordValid && isPhoneValid
            }

            binding.registerButton.setOnClickListener {

                getUserInput()
                if (firstName.isNotEmpty() && lastName.isNotEmpty() && phone.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty() && isFormValid()) {
                    val user = UserEntity(
                        firstName = firstName,
                        lastName = lastName,
                        phoneNumber = phone,
                        email = email,
                        password = password
                    )

                    binding.progressCircular.visibility = View.VISIBLE
                    binding.registerButton.alpha = 0.5f

                    lifecycleScope.launch {
                        authViewModel.insetUser(user)

                        Log.e(REGISTERED, " Registration Success")

                        delay(1000)

                        showSuccessDialog()

                        binding.progressCircular.visibility = View.GONE
                        binding.registerButton.alpha = 1f

                    }
                } else {
                    Log.e(REGISTERED, " Registration Failed")
                    binding.progressCircular.visibility = View.GONE
                    binding.registerButton.alpha = 1f
                    Toast.makeText(requireContext(), "Registration Failed", Toast.LENGTH_SHORT)
                        .show()
                }

            }
        }

        binding.backToLogin.setOnClickListener {
            findNavController().navigate(R.id.action_registerFragment_to_loginFragment)
        }

    }

    private fun getUserInput() {
        firstName = binding.userFirstNameInputEditText.text.toString()
        lastName = binding.userLastNameInputEditText.text.toString()
        phone = binding.usePhoneNumberInputEditText.text.toString()
        email = binding.emailEditText.text.toString()
        password = binding.passwordEditText.text.toString()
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
        private const val REGISTERED = "RegisterFragment"
    }
}