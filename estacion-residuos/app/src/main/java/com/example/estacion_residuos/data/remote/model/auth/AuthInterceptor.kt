package com.example.estacion_residuos.data.remote.model.auth

import android.content.Context
import com.example.estacion_residuos.data.session.SessionManager
import okhttp3.Interceptor
import okhttp3.Response
import android.util.Log

class AuthInterceptor(
    context: Context
) : Interceptor {

    private val appContext = context.applicationContext

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val path = request.url.encodedPath
        if (path.contains("login") || path.contains("refresh") || path.contains("signup")) {
            return chain.proceed(chain.request())
        }

        val token = SessionManager.getTokenAccess(appContext)
        // EL inicio de sesion se hace bien pero me saca al toque de la app
        //Tengo que ver si el token se guarda antes de hacer la peticion de datos_usuario
        //Solucion: commit en el SessionManager para los tokens
        Log.d("DEBUG_RED", "Petición a: $path - Token presente: ${!token.isNullOrEmpty()}")

        val requestBuilder = chain.request().newBuilder()

        if (!token.isNullOrEmpty()) {
            requestBuilder.addHeader(
                "Authorization",
                "Bearer $token"
            )
        }

        return chain.proceed(requestBuilder.build())
    }
}

