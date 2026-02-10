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

    // Build Retrofit API instance
    fun <Api> buildApiForCountryList(api: Class<Api>): Api {

        // Create OkHttp client with interceptors
        val client = OkHttpClient.Builder()
            .addInterceptor(NetworkInterceptor(context))         // Check network
            .addInterceptor(ErrorHandlingInterceptor(context))   // Handle errors
            .also { builder ->
                val logging = HttpLoggingInterceptor()
                logging.setLevel(HttpLoggingInterceptor.Level.BODY) // Log requests
                builder.addInterceptor(logging)
            }
            .build()

        // Create Retrofit instance
        return Retrofit.Builder()
            .baseUrl(Constants.BASE_URL)                        // Base URL
            .client(client)                                     // Attach client
            .addConverterFactory(GsonConverterFactory.create())  // JSON parser
            .build()
            .create(api)                                        // Create API service
    }
}
