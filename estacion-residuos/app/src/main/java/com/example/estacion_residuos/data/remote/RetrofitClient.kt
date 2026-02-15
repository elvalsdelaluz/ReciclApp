package com.example.estacion_residuos.data.remote

import android.content.Context
import com.example.estacion_residuos.data.remote.model.auth.AuthApi
import com.example.estacion_residuos.data.remote.model.auth.AuthInterceptor
import com.example.estacion_residuos.data.remote.model.auth.TokenAuthenticator
import com.example.estacion_residuos.data.remote.model.ranking.RankingApi
import com.example.estacion_residuos.data.remote.model.residuoStat.ResiduoStatApi
import com.example.estacion_residuos.data.remote.model.userData.UserDataApi
import com.example.estacion_residuos.data.remote.model.residuos.ResiduosApi
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.estacion_residuos.BuildConfig

object RetrofitClient {

    private const val BASE_URL = BuildConfig.BASE_URL_ESTACION_RESIDUOS_BACKEND

    lateinit var retrofit: Retrofit
    lateinit var authApi: AuthApi
    lateinit var userDataApi: UserDataApi
    lateinit var rankingApi: RankingApi
    lateinit var residuosApi: ResiduosApi

    lateinit var residuoStatApi: ResiduoStatApi
    private val logging = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }
    private lateinit var client: OkHttpClient

    private fun createRefreshApi(): AuthApi {
        val basicClient = OkHttpClient.Builder().build()
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(basicClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(AuthApi::class.java)
    }

    fun init (context: Context){
        val refreshApi = createRefreshApi()

        client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .addInterceptor(AuthInterceptor(context))
            .authenticator(TokenAuthenticator(context, refreshApi)) // Agregamos el authenticator
            .build()

        retrofit = Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build()

        authApi = retrofit.create(AuthApi::class.java)
        userDataApi = retrofit.create(UserDataApi::class.java)
        rankingApi = retrofit.create(RankingApi::class.java)
        residuosApi = retrofit.create(ResiduosApi::class.java)
        residuoStatApi = retrofit.create(ResiduoStatApi::class.java)
    }
}
