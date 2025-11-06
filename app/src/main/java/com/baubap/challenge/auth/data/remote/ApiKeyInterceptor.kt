package com.baubap.challenge.auth.data.remote

import com.baubap.challenge.core.Constants
import okhttp3.Interceptor
import okhttp3.Response

class ApiKeyInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()

        val requestWithApiKey = originalRequest.newBuilder()
            .header(Constants.API_KEY_HEADER, Constants.API_KEY)
            .build()

        return chain.proceed(requestWithApiKey)
    }
}
