package com.tech.data

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.tech.data.remote.ApiService
import com.tech.data.remote.dto.request.RegisterRequest
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Before
import org.junit.Test
import retrofit2.Retrofit

class ApiServiceTest {

    private lateinit var mockWebServer: MockWebServer
    private lateinit var apiService: ApiService

    @Before
    fun setup() {
        mockWebServer = MockWebServer()
        mockWebServer.start()

        val contentType = "application/json".toMediaType()
        val json = Json { ignoreUnknownKeys = true }

        val retrofit = Retrofit.Builder()
            .baseUrl(mockWebServer.url("/"))
            .addConverterFactory(json.asConverterFactory(contentType))
            .build()

        apiService = retrofit.create(ApiService::class.java)
    }

    @After
    fun tearDown() {
        mockWebServer.shutdown()
    }

    @Test
    fun `register returns success with valid response`() = runBlocking {
        // Arrange
        val mockResponse = """
            {
                "id": 1,
                "token": "abc123"
            }
        """.trimIndent()
        mockWebServer.enqueue(MockResponse().setBody(mockResponse).setResponseCode(200))

        // Act
        val response = apiService.register(RegisterRequest("test@test.com", "1234"))

        // Assert
        assertEquals(true, response.isSuccessful)
        assertEquals(1, response.body()?.id)
        assertEquals("abc123", response.body()?.token)
    }
}