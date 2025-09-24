package com.fastspring.example.androidwithwebview.fs

import android.webkit.JavascriptInterface

interface FSCheckoutListener {

    @JavascriptInterface
    fun checkoutResult( result: String )
}