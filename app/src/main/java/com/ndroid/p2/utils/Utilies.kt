package com.ndroid.p2.utils

import android.util.Patterns


/**
 * Created by Nityen on 24-10-2025.
 */


class Utilies {
    companion object {
        fun String.isEmailValid(): Boolean {
            return Patterns.EMAIL_ADDRESS.matcher(this).matches()
        }
    }
}