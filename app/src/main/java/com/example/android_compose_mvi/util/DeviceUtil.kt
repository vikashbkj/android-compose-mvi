package com.example.android_compose_mvi.util

import android.os.Build

fun isEmulator(): Boolean {
    return (Build.FINGERPRINT.startsWith("generic"))
            || Build.FINGERPRINT.startsWith("unknown")
            || Build.MODEL.contains("google_sdk")
            || Build.MODEL.contains("Emulator")
            || Build.MODEL.contains("Android SDK built for x86")
            || Build.MANUFACTURER.contains("Genymotion")
            || Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic")
            || "google_sdk" == Build.PRODUCT
}

fun getDensityDpi(densityDpi: Int): String {
    return when(densityDpi) {
        120 -> "ldpi"
        160 -> "mdpi"
        213 -> "tvdpi"
        240 -> "hdpi"
        320 -> "xhdpi"
        460 -> "xxhdpi"
        600 -> "xxxhdpi"
        0xfffe -> "anydpi"
        0xffff -> "nodpi"
        else -> ""
    }
}