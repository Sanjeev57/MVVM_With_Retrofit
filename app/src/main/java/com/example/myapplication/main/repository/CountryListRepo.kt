package com.example.myapplication.main.repository

import com.example.myapplication.data.network.SafeApiCall
import com.example.myapplication.main.api.CountryListApi

class CountryListRepo(private val api: CountryListApi) : SafeApiCall {

    // Call API safely using your SafeApiCall wrapper
    suspend fun countryListRepo() = safeApiCall { api.countryListRepo() }

}