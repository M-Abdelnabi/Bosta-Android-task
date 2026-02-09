package com.example.test_bosta_task.data.utils

import com.example.test_bosta_task.domain.model.DataError
import com.example.test_bosta_task.domain.model.Resource
import retrofit2.HttpException
import java.io.IOException

suspend fun <T> safeApiCall(apiCall: suspend () -> T): Resource<T> {
    return try {
        Resource.Success(apiCall())
    } catch (e: HttpException) {
        Resource.Error(DataError.Server(e.code(), e.message() ?: "Server error"))
    } catch (e: IOException) {
        Resource.Error(DataError.Network(e.message ?: "Network error"))
    } catch (e: Exception) {
        Resource.Error(DataError.Unknown(e.message ?: "Unknown error"))
    }
}
