package com.example.android_compose_mvi.data.repositories

import com.example.android_compose_mvi.data.DataNotAvailableException
import com.example.android_compose_mvi.data.ExceptionUtils

/**
 * This data getter function fetches data from network and memory cache
 */
suspend fun <T> dataGetter(
    preferCache: Boolean,
    getNetworkDataFunction: suspend () -> T,
    getMemCacheDataFunction: suspend () -> T,
    postDataFunction: suspend (T) -> Unit = {}
): T {
    return if (preferCache) {
        tryCacheThenNetwork(getMemCacheDataFunction, getNetworkDataFunction, postDataFunction)
    } else {
        tryNetworkThenCache(getMemCacheDataFunction, getNetworkDataFunction, postDataFunction)
    }
}

suspend fun <T> tryCacheThenNetwork(
    cacheGetter: suspend () -> T,
    networkGetter: suspend () -> T,
    postDataFunction: suspend (T) -> Unit
): T {
    return try {
        cacheGetter.invoke()
    } catch (e: DataNotAvailableException) {
        networkGetter.invoke().also {
            postDataFunction.invoke(it)
        }
    }
}

suspend fun <T> tryNetworkThenCache(
    cacheGetter: suspend () -> T,
    networkGetter: suspend () -> T,
    postDataFunction: suspend (T) -> Unit
): T {
    return try {
        networkGetter.invoke().also {
            postDataFunction.invoke(it)
        }
    } catch (e: Exception) {
        if (ExceptionUtils.isNetworkError(e)) {
            cacheGetter.invoke()
        } else {
            throw e
        }
    }
}

/**
 * This data getter function fetches data from network and memory cache and disk(persistent - storage)
 */
suspend fun <T> dataGetter(
    preferCache: Boolean,
    getNetworkDataFunction: suspend () -> T,
    getMemCacheDataFunction: suspend () -> T,
    getDiskDataFunction: suspend () -> T,
    postDataFunction: suspend (T) -> Unit = {}
): T {
    return if (preferCache) {
        tryMemCacheThenDiskThenNetwork(
            memCacheGetter = getMemCacheDataFunction,
            diskGetter = getDiskDataFunction,
            networkGetter = getNetworkDataFunction,
            postDataFunction = postDataFunction
        )
    } else {
        tryNetworkThenMemCacheThenDisk(
            memCacheGetter = getMemCacheDataFunction,
            diskGetter = getDiskDataFunction,
            networkGetter = getNetworkDataFunction,
            postDataFunction = postDataFunction
        )
    }
}

suspend fun <T> tryMemCacheThenDiskThenNetwork(
    memCacheGetter: suspend () -> T,
    diskGetter: suspend () -> T,
    networkGetter: suspend () -> T,
    postDataFunction: suspend (T) -> Unit
): T {
    return try {
        memCacheGetter.invoke()
    } catch (e: DataNotAvailableException) {
        try {
            diskGetter.invoke()
        } catch (e: DataNotAvailableException) {
            networkGetter.invoke().also {
                postDataFunction.invoke(it)
            }
        }
    }
}

suspend fun <T> tryNetworkThenMemCacheThenDisk(
    memCacheGetter: suspend () -> T,
    diskGetter: suspend () -> T,
    networkGetter: suspend () -> T,
    postDataFunction: suspend (T) -> Unit
): T {
    return try {
        networkGetter.invoke().also {
            postDataFunction.invoke(it)
        }
    } catch (e: Exception) {
        if (ExceptionUtils.isNetworkError(e)) {
            try {
                memCacheGetter.invoke()
            } catch (e: DataNotAvailableException) {
                diskGetter.invoke()
            }
        } else {
            throw e
        }
    }
}