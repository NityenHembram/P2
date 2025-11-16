package com.ndroid.p2.utils

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.ndroid.p2.models.LoginResponse
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject


/**
 * Created by Nityen on 23-10-2025.
 */

interface PreferencesManager {
    var accessToken: String?
    var refreshToken: String?
    var isLoggedIn: Boolean
    var userId: Long
    fun saveLoginData(loginResponse: LoginResponse)
    fun getStoredLoginResponse(): LoginResponse?
    fun clearAuthData()
    fun hasValidTokens(): Boolean
}

class SharePreferenceManger @Inject constructor(@ApplicationContext context: Context) :
    PreferencesManager {

    companion object {
        private const val PREFS_NAME = "app_shared_prefs"
        private const val KEY_ACCESS_TOKEN = "access_token"
        private const val KEY_REFRESH_TOKEN = "refresh_token"
        private const val KEY_USER_ID = "user_id"
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_LAST_LOGIN = "last_login"
    }

    private val preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    override var accessToken: String?
        get() = preferences.getString(KEY_ACCESS_TOKEN, null)
        set(value) = preferences.edit { putString(KEY_ACCESS_TOKEN, value) }

    override var refreshToken: String?
        get() = preferences.getString(KEY_REFRESH_TOKEN, null)
        set(value) = preferences.edit { putString(KEY_REFRESH_TOKEN, value) }

    override var isLoggedIn: Boolean
        get() = preferences.getBoolean(KEY_IS_LOGGED_IN, false)
        set(value) = preferences.edit { putBoolean(KEY_IS_LOGGED_IN, value) }

    override var userId: Long
        get() = preferences.getLong(KEY_USER_ID, -1L)
        set(value) = preferences.edit { putLong(KEY_USER_ID, value) }

    override fun saveLoginData(loginResponse: LoginResponse) {
        if(loginResponse.data != null){
            preferences.edit {
                putString(KEY_ACCESS_TOKEN, loginResponse.data.access_token)
                putString(KEY_REFRESH_TOKEN, loginResponse.data.refresh_token)
                putBoolean(KEY_IS_LOGGED_IN, true)
                putLong(KEY_LAST_LOGIN, System.currentTimeMillis())
                putLong(KEY_USER_ID, loginResponse.data.id)
            }
        }
    }

    override fun getStoredLoginResponse(): LoginResponse? {
        val accessToken = this.accessToken
        val refreshToken = this.refreshToken
        val userId = this.userId

        return if (!accessToken.isNullOrEmpty() && !refreshToken.isNullOrEmpty()) {
            LoginResponse(
                statusCode = 200,
                message = "Login successful (from stored data)",
                data = com.ndroid.p2.models.AuthData(
                    access_token = accessToken,
                    refresh_token = refreshToken,
                    id = userId
                )
            )
        } else {
            null
        }
    }

    override fun clearAuthData() {
        preferences.edit {
            remove(KEY_ACCESS_TOKEN)
            remove(KEY_REFRESH_TOKEN)
            remove(KEY_IS_LOGGED_IN)
            remove(KEY_USER_ID)
        }
    }

    override fun hasValidTokens(): Boolean {
        return !accessToken.isNullOrEmpty() && !refreshToken.isNullOrEmpty()
    }

    private inline fun SharedPreferences.edit(
        commit: Boolean = false,
        action: SharedPreferences.Editor.() -> Unit
    ) {
        val editor = edit()
        editor.action()
        if (commit) {
            editor.commit()
        } else {
            editor.apply()
        }
    }
}


//class SharePreferenceManger private constructor( context: Context) {
//
//    companion object {
//
//        private const val PREFS_NAME = "app_shared_prefs"
//        private const val KEY_ACCESS_TOKEN = "access_token"
//        private const val KEY_REFRESH_TOKEN = "refresh_token"
//        private const val KEY_USER_ID = "user_id"
//        private const val KEY_IS_LOGGED_IN = "is_logged_in"
//        private const val KEY_LAST_LOGIN = "last_login"
//
//
//        private var instance: SharePreferenceManger? = null
//
//
//        fun getInstance(context: Context): SharePreferenceManger {
//            return instance ?: synchronized(this) {
//                instance ?: SharePreferenceManger(context.applicationContext)
//            }
//        }
//    }
//
//    private var preferences = context.getSharedPreferences(PREFS_NAME,Context.MODE_PRIVATE)
//
//    var accessToken
//        get() = preferences.getString(KEY_ACCESS_TOKEN,"")
//        set(value) = preferences.edit {
//            putString(KEY_ACCESS_TOKEN, value)
//        }
//    var refreshToken: String?
//        get() = preferences.getString(KEY_REFRESH_TOKEN, null)
//        set(value) = preferences.edit { putString(KEY_REFRESH_TOKEN, value) }
//
//    // User data
//    var userId: Long
//        get() = preferences.getLong(KEY_USER_ID, -1L)
//        set(value) = preferences.edit { putLong(KEY_USER_ID, value) }
//
//    var isLoggedIn: Boolean
//        get() = preferences.getBoolean(KEY_IS_LOGGED_IN, false)
//        set(value) = preferences.edit { putBoolean(KEY_IS_LOGGED_IN, value) }
//
//    var lastLogin: Long
//        get() = preferences.getLong(KEY_LAST_LOGIN, 0L)
//        set(value) = preferences.edit { putLong(KEY_LAST_LOGIN, value) }
//
//    // Helper functions
//    fun saveLoginData(loginResponse: LoginResponse) {
//        preferences.edit {
//            putString(KEY_ACCESS_TOKEN, loginResponse.data.accessToken)
//            putString(KEY_REFRESH_TOKEN, loginResponse.data.refreshToken)
//            putBoolean(KEY_IS_LOGGED_IN, true)
//            putLong(KEY_LAST_LOGIN, System.currentTimeMillis())
//            // You might want to extract and save user ID from the token if needed
//        }
//    }
//
//    fun clearAuthData() {
//        preferences.edit {
//            remove(KEY_ACCESS_TOKEN)
//            remove(KEY_REFRESH_TOKEN)
//            remove(KEY_IS_LOGGED_IN)
//            remove(KEY_USER_ID)
//            // Don't clear lastLogin if you want to track it
//        }
//    }
//
//    fun hasValidTokens(): Boolean {
//        return !accessToken.isNullOrEmpty() && !refreshToken.isNullOrEmpty()
//    }
//
//    // Extension function for easier editing
//    private inline fun SharedPreferences.edit(
//        commit: Boolean = false,
//        action: SharedPreferences.Editor.() -> Unit
//    ) {
//        val editor = edit()
//        editor.action()
//        if (commit) {
//            editor.commit()
//        } else {
//            editor.apply()
//        }
//    }
//}