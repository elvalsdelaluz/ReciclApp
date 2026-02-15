package com.example.estacion_residuos.data.session

import android.content.Context
import androidx.core.content.edit

object SessionManager {
    private const val PREF_NAME = "user_session"
    private const val KEY_ACCESS_TOKEN = "access"
    private const val KEY_REFRESH_TOKEN = "refresh"
    private const val KEY_ID = "id"
    private const val KEY_USERNAME = "username"
    private const val FIRST_LOGIN = "first_login"

    // Prefs para la mostrar el mensaje de bienvenida 1 sólo vez
    private fun persistentPrefs(context: Context) =
        context.getSharedPreferences("persistent_prefs", Context.MODE_PRIVATE)

    private fun prefs(context: Context) =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun saveToken(
        context: Context,
        token: String,
        refresh: String,
    ) {
        prefs(context).edit {
            putString(KEY_ACCESS_TOKEN, token).commit()
            putString(KEY_REFRESH_TOKEN, refresh).commit()
        }
    }

    fun saveDataUser(
        context: Context,
        id: Int,
        username: String
    ) {
        prefs(context).edit {
            putInt(KEY_ID, id)
            putString(KEY_USERNAME, username)
            putBoolean(FIRST_LOGIN, true)
        }
    }

        fun getTokenAccess(context: Context): String? =
            prefs(context).getString(KEY_ACCESS_TOKEN, null)

        fun getTokenRefresh(context: Context): String? =
            prefs(context).getString(KEY_REFRESH_TOKEN, null)

        fun getUserId(context: Context): Int? =
            if (prefs(context).contains(KEY_ID))
                prefs(context).getInt(KEY_ID, -1)
            else null

        fun getUsername(context: Context): String? =
            prefs(context).getString(KEY_USERNAME, null)

        fun isLoggedIn(context: Context): Boolean =
            getTokenAccess(context) != null && getUserId(context) != -1

        fun updateAccessToken(context: Context, newAccess: String) {
            prefs(context).edit {
               putString(KEY_ACCESS_TOKEN, newAccess)
           }
        }

        fun clearSession(context: Context) {
            prefs(context).edit { clear() }
        }
    
}