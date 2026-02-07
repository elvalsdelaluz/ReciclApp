package com.example.estacion_residuos.data.remote.model.auth

import android.content.Context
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
        // 1. Obtenemos el refresh token guardado
        val refreshToken = SessionManager.getTokenRefresh(context) ?: return null

        // 2. Intentamos refrescar el token
        val refreshResponse = kotlinx.coroutines.runBlocking {
            authApi.refreshToken(RefreshRequest(refreshToken))
        }

        return if (refreshResponse.isSuccessful) {
            val newAccessToken = refreshResponse.body()?.access
            if (newAccessToken != null) {
                // 3. Guardamos el nuevo token
                SessionManager.updateAccessToken(context, newAccessToken)

                // 4. Reintentamos la petición original con el nuevo token
                response.request.newBuilder()
                    .header("Authorization", "Bearer $newAccessToken")
                    .build()
            } else null
        } else {
            // 5. Si el refresh también falla (401), el refresh token expiró.
            SessionManager.clearSession(context)
            AuthEvents.triggerLogout()
            return null
        }
    }
}