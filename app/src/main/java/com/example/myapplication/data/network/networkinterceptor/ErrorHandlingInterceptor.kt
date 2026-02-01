package com.example.myapplication.data.network.networkinterceptor

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import com.google.gson.JsonParseException
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
import org.json.JSONObject


class ErrorHandlingInterceptor(var context: Context) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request: Request = chain.request()
        val response: Response = chain.proceed(request)

        // todo deal with the issues the way you need to
        return when (response.code) {
            410 -> {
                response
            }

            405 -> {
                response
            }

             400 -> {
                 response
             }

            415 -> {
                Handler(Looper.getMainLooper()).post {
                    Toast.makeText(
                        context,
                        "Please try later", Toast.LENGTH_LONG
                    )
                        .show()
                }
                response
            }

            204 -> {

                response
            }

            401 -> {



                response
            }

            500 -> {
                Handler(Looper.getMainLooper()).post {
                    Toast.makeText(
                        context,
                        "Please Check corresponding api",
                        Toast.LENGTH_LONG
                    )
                        .show()
                }
                response
            }

            404 -> {
                Handler(Looper.getMainLooper()).post {
                    Toast.makeText(
                        context,
                        "Some Thing Went Wrong", Toast.LENGTH_LONG
                    )
                        .show()
                }
                response
            }

            429 -> {
                Handler(Looper.getMainLooper()).post {
                    Toast.makeText(
                        context,
                       "Server related issues in the API, please refresh in some time",
                        Toast.LENGTH_LONG
                    )
                        .show()
                }
                response
            }

            else -> {


                if (!response.isSuccessful) {
                    var jsonObj: JSONObject
                    try {
                        jsonObj = JSONObject(response.body?.string()!!)
                        val message = jsonObj.optString("Message")
                        Handler(Looper.getMainLooper()).post {
                            if (message.isBlank()) {
                                return@post
                            }
                            Toast.makeText(context, message, Toast.LENGTH_LONG).show()
                        }
                    } catch (e: JsonParseException) {
                        jsonObj = JSONObject(response.body?.string()!!)
                        val newBody = jsonObj.optJSONObject("errorDescription")
                        val msg = newBody.optString("Message")
                        Handler(Looper.getMainLooper()).post {
                            if (msg.isBlank()) {
                                return@post
                            }
                            Toast.makeText(context, msg, Toast.LENGTH_LONG)
                                .show()
                        }
                    }
                }
                response
            }
        }
    }
}
