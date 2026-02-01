package com.example.myapplication.main.api

import com.example.myapplication.main.reponse.CountryResponse
import retrofit2.http.GET


interface CountryListApi {

    @GET("countries")
    suspend fun countryListRepo(): CountryResponse

}