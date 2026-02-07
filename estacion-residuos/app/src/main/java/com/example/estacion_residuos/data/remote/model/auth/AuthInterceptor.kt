package com.example.estacion_residuos.data.remote.model.auth

import android.content.Context
import com.example.estacion_residuos.data.session.SessionManager
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(
    context: Context
) : Interceptor {

    private val appContext = context.applicationContext

    override fun intercept(chain: Interceptor.Chain): Response {

        val path = chain.request().url.encodedPath
        if (path.contains("login") || path.contains("refresh") || path.contains("signup")) {
            return chain.proceed(chain.request())
        }

        val token = SessionManager.getTokenAccess(appContext)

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

