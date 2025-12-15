package com.example.estacion_residuos.data.remote

import com.example.estacion_residuos.data.remote.model.auth.AuthApi
import com.example.estacion_residuos.data.remote.model.ranking.RankingApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL =
        "https://verbose-engine-v579pjqgq57fw56g-8000.app.github.dev/"

    // 10.0.2.2 = localhost desde el emulador

    val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val authApi: AuthApi by lazy {
        retrofit.create(AuthApi::class.java)
    }

    val rankingApi: RankingApi by lazy {
        retrofit.create(RankingApi::class.java)
    }

}
