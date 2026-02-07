package com.example.estacion_residuos.data.remote.model.auth

import android.content.Context
import android.util.Log
import com.example.estacion_residuos.data.session.SessionManager
import com.example.estacion_residuos.ui.auth.AuthEvents
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route

class TokenAuthenticator(
    private val context: Context,
    private val authApi: AuthApi // Pasamos la API para hacer el refresh
) : Authenticator {

    override fun authenticate(route: Route?, response: Response): Request? {
        Log.d("DEBUG_AUTH", "1. ¡401 detectado! Entrando al Authenticator...")
        // 1. Obtenemos el refresh token guardado
        val refreshToken = SessionManager.getTokenRefresh(context)

        if (refreshToken.isNullOrEmpty()) {
            Log.e("DEBUG_AUTH", "2. No hay Refresh Token guardado. ABORTOOOO LEGAL.")
            return null // Cortamos acá
        }

        // 2. Intentamos refrescar el token
        val refreshResponse = runBlocking {
            Log.d("DEBUG_AUTH", "3. Intentando refrescar token en el servidor...")
            authApi.refreshToken(RefreshRequest(refreshToken))
        }

        return if (refreshResponse.isSuccessful) {
            Log.d("DEBUG_AUTH", "4. Refresh EXITOSO. Nuevo access token obtenido.")
            val newAccessToken = refreshResponse.body()?.access
            if (newAccessToken != null) {
                // 3. Guardamos el nuevo token
                SessionManager.updateAccessToken(context, newAccessToken)
                // 4. Reintentamos la petición original con el nuevo token
                response.request.newBuilder()
                    .header("Authorization", "Bearer $newAccessToken")
                    .build()
            }
            else null
        }else {
            // 5. El servidor rechazó el refresh (ej: pasaron 7 días y expiró todo)
            Log.e("DEBUG_AUTH", "4. Refresh FALLIDO. Código: ${refreshResponse.code()}")
            SessionManager.clearSession(context)
            AuthEvents.triggerLogout()
            null
        }
    }
}