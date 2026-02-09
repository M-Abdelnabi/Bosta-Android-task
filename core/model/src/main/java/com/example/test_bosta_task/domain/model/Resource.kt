package com.example.test_bosta_task.domain.model

sealed interface Resource<out T> {
    data class Success<T>(val data: T) : Resource<T>
    data class Error(val error: DataError) : Resource<Nothing>
}

sealed interface DataError {
    val message: String

    data class Network(override val message: String) : DataError
    data class Server(val code: Int, override val message: String) : DataError
    data class Unknown(override val message: String) : DataError
}
