package com.example.myapplication.data.network

import okhttp3.ResponseBody

// class to wrap the API response because API sometime returns response and sometime some errors
// so to handle the API success and errors we create a sealed class


sealed class Resource<out T> {
    data class Success<out T>(val value: T) : Resource<T>() // to wrap the success response
    data class Failure(                                     // to handle  the errors
        val isNetworkError: Boolean,
        val errorCode: Int?,
        val errorBody: ResponseBody?
    ) : Resource<Nothing>()
    object Loading : Resource<Nothing>()
}