package com.example.estacion_residuos.data.remote

import android.content.Context
import com.example.estacion_residuos.data.remote.model.auth.AuthApi
import com.example.estacion_residuos.data.remote.model.auth.AuthInterceptor
import com.example.estacion_residuos.data.remote.model.ranking.RankingApi
import com.example.estacion_residuos.data.remote.model.residuoStat.ResiduoStatApi
import com.example.estacion_residuos.data.remote.model.userData.UserDataApi
import com.example.estacion_residuos.data.remote.model.residuos.ResiduosApi
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

object RetrofitClient {

    //private const val BASE_URL = "https://verbose-engine-v579pjqgq57fw56g-8000.app.github.dev/"

    private const val BASE_URL="https://supreme-invention-xgq9v64jw6c66r6-8000.app.github.dev/"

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

    fun init (context: Context){
        client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .addInterceptor(AuthInterceptor(context))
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
