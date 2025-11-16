package com.ndroid.p2.testPractice


/**
 * Created by Nityen on 07-11-2025.
 */


class StringUtility {

    fun reverseString(inputString: String): String{
        return inputString.reversed()
    }

    fun isPalindrome(input: String): Boolean{
       return input == input.reversed()
    }


    fun countVowels(input: String): Int{
        val vowels = listOf('a', 'e', 'i', 'o', 'u')
        return input.lowercase().count { it in vowels }
    }

}