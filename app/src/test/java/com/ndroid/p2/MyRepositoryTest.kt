package com.ndroid.p2

import androidx.lifecycle.viewmodel.compose.viewModel
import com.ndroid.p2.models.product.ProductResponse
import com.ndroid.p2.models.users.User
import com.ndroid.p2.models.users.UserDetailsResponse
import com.ndroid.p2.network.NetworkResult
import com.ndroid.p2.network.RetrofitApiService
import com.ndroid.p2.repo.MyRepositoryImpl
import io.mockk.*
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Test
import retrofit2.Response
import kotlin.collections.emptyList
import kotlin.test.assertEquals
import kotlin.test.assertTrue


/**
 * Created by Nityen on 07-11-2025.
 */


class MyRepositoryTest {

    private val retrofitService = mockk<RetrofitApiService>()

    private val repository = MyRepositoryImpl(retrofitService)

    @Test
    fun `getUserById with existing user should return success`() = runTest {
        // Arrange
        val testUser = UserDetailsResponse(
            statusCode = 200,
            message = "User found",
            data = User(
                id = 1,
                name = "Nityen",
                email = "nityennk@gmail.com",
                phone = "+2193281983021",
                createdAt = "2025-10-31T16:30:25.012449",
                updatedAt = "2025-10-31T16:30:25.012449",
                address = "Bengaluru",
                cart = null,
                orders = emptyList<Any>(),
                reviews = emptyList<Any>(),
                wishlistProducts = emptyList()
            )
        )
        val mockResponse = Response.success(testUser)


        coEvery { retrofitService.getUserById(1) } returns mockResponse

        // Act
        val result = repository.getUserById(1)

        // Assert
        @Test
        fun `init should load products and profile data`() = runTest {
            // Arrange
            val mockProducts = listOf(
                Product(id = 1, name = "Product 1", price = 10.0, category = "Electronics"),
                Product(id = 2, name = "Product 2", price = 20.0, category = "Clothing")
            )
            val mockUser = User(id = 1, name = "John", email = "john@test.com")

            coEvery { mockRepository.getProductList() } returns NetworkResult.Success(
                ProductResponse(data = mockProducts)
            )
            coEvery { mockPrefs.userId } returns "1"
            coEvery { mockRepository.getUserById(1) } returns NetworkResult.Success(
                UserResponse(data = mockUser) // You might need to create this wrapper
            )
            coEvery { mockPrefs.isLoggedIn } returns true

            // Act - ViewModel is already initialized in @Before
            advanceUntilIdle() // Wait for init coroutines to complete

            // Assert
            assertEquals(2, viewModel.products.size)
            assertEquals(mockUser, viewModel.currentUser)
            assertTrue(viewModel.isLoggedIn)
        }

        coVerify { retrofitService.getUserById(1) }
    }

    @Test
    fun `getUserById with non-existing user should return error`() = runTest {
        val errorResponse = Response.error<UserDetailsResponse>(444, mockk(relaxed = true))

        coEvery { retrofitService.getUserById(444) } returns errorResponse

        val response = repository.getUserById(444)

        assertTrue(response is NetworkResult.Error)
        assertTrue(response.message?.contains("Something went wrong") == true)

        coVerify { retrofitService.getUserById(444) }
    }

    @Test
    fun `getUserId with no network should return Network Error`() = runTest {
        coEvery { retrofitService.getUserById(1) } throws Exception("Network Error")

        val response = repository.getUserById(1)

        assertTrue(response is NetworkResult.Error)
        assertTrue(response.message.equals("Network Error"))

        coVerify { retrofitService.getUserById(1) }
    }


    @Test
    fun `getUserId with empty response should throw error`() = runTest {
        val mockResponse =  Response.success<UserDetailsResponse>(null)
        coEvery { retrofitService.getUserById(1)  } returns mockResponse

        val result = repository.getUserById(1)

        assertTrue(result is NetworkResult.Error)
        assertEquals(result.message, "Something went wrong")

        coVerify { retrofitService.getUserById(1) }
    }


}


//@Test
//fun `getUserById with non-existing user should return error`() = runTest {
//    // Arrange
//    val errorResponse = Response.error<UserDetailsResponse>(404, mockk(relaxed = true))
//
//    coEvery { retrofitService.getUserById(999) } returns errorResponse
//
//    // Act
//    val result = repository.getUserById(999)
//
//    // Assert
//    assertTrue(result is NetworkResult.Error)
//    assertTrue(result.message?.contains("HTTP 404") == true)
//
//    coVerify { retrofitService.getUserById(999) }
//}
//
//@Test
//fun `getUserById with network exception should return error`() = runTest {
//    // Arrange
//    coEvery { retrofitService.getUserById(1) } throws Exception("Network error")
//
//    // Act
//    val result = repository.getUserById(1)
//
//    // Assert
//    assertTrue(result is NetworkResult.Error)
//    assertEquals("Network error", result.message)
//
//    coVerify { retrofitService.getUserById(1) }
//}
//
//@Test
//fun `getUserById with empty response body should return error`() = runTest {
//    // Arrange
//    val mockResponse = Response.success<UserDetailsResponse>(null)
//
//    coEvery { retrofitService.getUserById(1) } returns mockResponse
//
//    // Act
//    val result = repository.getUserById(1)
//
//    // Assert
//    assertTrue(result is NetworkResult.Error)
//    assertEquals("Empty response body", result.message)
//
//    coVerify { retrofitService.getUserById(1) }
//}