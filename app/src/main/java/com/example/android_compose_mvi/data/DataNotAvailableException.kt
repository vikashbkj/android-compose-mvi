package com.example.android_compose_mvi.data

import java.io.IOException

class DataNotAvailableException : IOException {
    constructor()
    constructor(message: String?): super(message)
    constructor(message: String?, cause: Throwable?): super(message, cause)
    constructor(cause: Throwable?): super(cause)
}