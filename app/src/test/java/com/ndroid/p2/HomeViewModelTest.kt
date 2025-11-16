package com.ndroid.p2

import androidx.compose.runtime.mutableStateListOf
import com.ndroid.p2.models.product.Product
import com.ndroid.p2.models.product.ProductResponse
import com.ndroid.p2.models.users.User
import com.ndroid.p2.models.users.UserDetailsResponse
import com.ndroid.p2.network.NetworkResult
import com.ndroid.p2.repo.MyRepository
import com.ndroid.p2.screens.viewmodel.HomeViewModel
import com.ndroid.p2.utils.SharePreferenceManger
import io.mockk.coEvery
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import okhttp3.Dispatcher
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.mockito.kotlin.mock


/**
 * Created by Nityen on 14-11-2025.
 */

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

    private val testDispatcher = StandardTestDispatcher()
    private  val mockRepository = mock<MyRepository>()
    private  val mockSharePreferenceManger = mock<SharePreferenceManger>()
    private lateinit var viewModel: HomeViewModel


    @Before
    fun setup(){
        Dispatchers.setMain(testDispatcher)
        viewModel = HomeViewModel(mockRepository, mockSharePreferenceManger)
    }


    @After
    fun tearDown(){
        Dispatchers.resetMain()
    }


    @Test
    fun `loadProduct should update state from loading to success` () = runTest {
        // Arrange
        val mockProduct = Product(
            id = 1,
            name = "Test Product",
            price = 99.99,
            category = "fashion",
            rating = 4.4,
            reviewCount = 10,
            description = "Test description",
            imageUrl = "https://example.com/image.jpg",
            stockQuantity = 50,
            brand = "Test Brand",
            createdAt = "2025-11-14T10:00:00Z",
            specifications =emptyList(),
            reviews = emptyList()
        )

        val mockResponse = ProductResponse(listOf(mockProduct))
        val networkResult = NetworkResult.Success(mockResponse)

        coEvery { mockRepository.getProductList() } returns networkResult

        // Act
        viewModel.loadProducts()
        advanceUntilIdle()

        // Assert
        assert(viewModel.products.isNotEmpty())
        assert(viewModel.products.size == 1)
        assert(viewModel.products[0].id == 1L)
        assert(viewModel.products[0].name == "Test Product")
    }


}