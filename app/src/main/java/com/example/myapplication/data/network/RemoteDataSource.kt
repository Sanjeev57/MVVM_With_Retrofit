package com.example.myapplication.data.network

import android.content.Context
import com.example.myapplication.data.network.networkinterceptor.ErrorHandlingInterceptor
import com.example.myapplication.data.network.networkinterceptor.NetworkInterceptor
import com.example.myapplication.helper.Constants
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RemoteDataSource(val context: Context) {

    fun <Api> buildApiForCountryList(
        api: Class<Api>,
    ): Api {
        val client = OkHttpClient.Builder()
            .addInterceptor(NetworkInterceptor(context))
            .addInterceptor(ErrorHandlingInterceptor(context))
            .also { client ->
                val logging = HttpLoggingInterceptor()
                logging.setLevel(HttpLoggingInterceptor.Level.BODY)
                client.addInterceptor(logging)
            }
            .build()

        return Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(api)
    }
}