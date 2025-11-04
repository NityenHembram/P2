package com.ndroid.p2.utils

sealed class AppScreens(val route: String){
    object LoginScreen : AppScreens("login")
    object HomeScreen : AppScreens("home")
    object DetailsScreen : AppScreens("details")

    fun withArgs(vararg args:String):String{
        return buildString {
            append(route)
            args.forEach { arg ->
                append("/$arg")
            }
        }
    }
}
