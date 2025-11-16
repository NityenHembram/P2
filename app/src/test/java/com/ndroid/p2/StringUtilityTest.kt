package com.ndroid.p2

import com.ndroid.p2.testPractice.StringUtility
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue


/**
 * Created by Nityen on 07-11-2025.
 */


class StringUtilityTest {

    val stringUtility = StringUtility()


    @Test
    fun `reverse string is correct`(){
        assertEquals("olleH",stringUtility.reverseString("Hello"))
    }


    @Test
    fun `is it palendrom`(){
        assertTrue(stringUtility.isPalindrome("racecar"))
    }

    @Test
    fun `count is correct`(){
        assertEquals(2,stringUtility.countVowels("hello"))
    }


}