package com.example.myapplication.di


import android.annotation.SuppressLint
import android.content.Context
import com.example.myapplication.data.network.RemoteDataSource
import com.example.myapplication.main.api.CountryListApi
import com.example.myapplication.main.repository.CountryListRepo

/**
 * A manual dependency provider. Acts like a DI container, but without Hilt.
 */
object AppModule {

    // Keep single instance of RemoteDataSource

    @SuppressLint("StaticFieldLeak")
    private var remoteDataSource: RemoteDataSource? = null

    fun provideRemoteDataSource(context: Context): RemoteDataSource {
        if (remoteDataSource == null) {
            remoteDataSource = RemoteDataSource(context.applicationContext)
        }
        return remoteDataSource!!
    }

    fun provideCountryListApi(context: Context): CountryListApi {
        return provideRemoteDataSource(context)
            .buildApiForCountryList(CountryListApi::class.java)
    }

    fun provideCountryListRepo(context: Context): CountryListRepo {
        return CountryListRepo(provideCountryListApi(context))
    }
}
