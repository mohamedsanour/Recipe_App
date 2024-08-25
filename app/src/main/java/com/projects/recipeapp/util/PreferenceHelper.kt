package com.projects.recipeapp.util

import android.content.Context
import android.content.Context.MODE_PRIVATE
import android.content.SharedPreferences

object PreferenceHelper {
    private const val PREF_NAME = "user_prefs"
    private const val IS_LOGGING = "isLoggingIn"
    private const val LOGGED_IN_EMAIL_PASSWORD = "logged_in"
    private const val IS_LOGGED_OUT = "logged_out"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREF_NAME, MODE_PRIVATE)
    }

    fun isLoggedIn(context: Context): Boolean {
        return getPrefs(context).getBoolean(IS_LOGGING, false)
    }

    fun setLoggedIn(context: Context, isLoggedIn: Boolean) {
        getPrefs(context).edit().putBoolean(IS_LOGGING, isLoggedIn).apply()
    }

    fun setLoggedOut(context: Context, isLoggedOut: Boolean) {

        getPrefs(context).edit().putBoolean(IS_LOGGED_OUT, isLoggedOut).apply()
    }

    fun isLoggedOut(context: Context): Boolean {
        return getPrefs(context).getBoolean(IS_LOGGED_OUT, false)
    }

    fun getLoggedInUserEmailAndPassword(context: Context, email: String?, password: String?) {
        getPrefs(context).edit().putString(LOGGED_IN_EMAIL_PASSWORD, "$email:$password").apply()
    }

    fun getLoggedInUserEmailAndPassword(context: Context): Pair<String?, String?>? {
        val emailAndPassword = getPrefs(context).getString(LOGGED_IN_EMAIL_PASSWORD, null)
        return emailAndPassword?.split(":")?.let {
            if (it.size == 2) Pair(it[0], it[1]) else null
        }
    }

    fun clear(context: Context) {
        getPrefs(context).edit().clear().apply()
    }
}