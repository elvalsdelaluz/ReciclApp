package com.example.estacion_residuos.data.remote

import android.content.Context
import com.example.estacion_residuos.data.remote.model.canje.CanjeApi
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.estacion_residuos.BuildConfig

object ServicioMailBeneficiosRetrofit {

    private const val BASE_URL= BuildConfig.BASE_URL_EMAIL_SERVICE

    lateinit var servicioMailBeneficio: Retrofit
    lateinit var canjeApi: CanjeApi

    val okHttp = OkHttpClient.Builder().build()

    fun init (context: Context){
        servicioMailBeneficio = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttp)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        canjeApi = servicioMailBeneficio.create(CanjeApi::class.java)
    }
}