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

        fun recentlyLogged(context: Context): Boolean =
            prefs(context).getBoolean(FIRST_LOGIN, false)

        fun markFirstLoginDone(context: Context) {
            prefs(context).edit { putBoolean(FIRST_LOGIN, false) }
        }

    fun saboteoAccess(context: Context) {
        prefs(context).edit().putString("access", "token_inventado_que_va_a_fallar").commit()
    }
}