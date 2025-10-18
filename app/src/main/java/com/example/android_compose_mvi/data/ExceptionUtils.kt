package com.example.android_compose_mvi.data

import java.io.IOException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.net.ssl.SSLException

object ExceptionUtils {

    fun isNetworkError(error: Throwable?): Boolean {
        if (error is UnknownHostException) return true
        if (error is SocketTimeoutException) return true
        if (error is SSLException) return true
        if (error is ConnectException) return true
        return error is IOException
    }
}