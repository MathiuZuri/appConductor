package com.example.appconductor.core.common

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Failure(
        val throwable: Throwable,
        val code: String? = null,
        val message: String? = throwable.message
    ) : Result<Nothing>()

    inline fun <R> fold(onSuccess: (T) -> R, onFailure: (Failure) -> R): R =
        when (this) {
            is Success -> onSuccess(data)
            is Failure -> onFailure(this)
        }
}

inline fun <T> runCatchingResult(block: () -> T): Result<T> =
    try { Result.Success(block()) } catch (t: Throwable) { Result.Failure(t) }