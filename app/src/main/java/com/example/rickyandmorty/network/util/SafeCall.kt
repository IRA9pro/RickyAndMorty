package com.example.rickyandmorty.network.util

import com.example.rickyandmorty.network.model.AppError
import com.example.rickyandmorty.network.model.DataResult
import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlin.coroutines.cancellation.CancellationException

suspend inline fun <reified T> safeCall(
    dispatcher: CoroutineDispatcher,
    crossinline execute: suspend () -> HttpResponse
): DataResult<T, AppError> {
    return withContext(context = dispatcher) {
        try {
            DataResult.Success(data = execute().body<T>())
        } catch (e: Exception) {
            if (e is CancellationException) throw e
            currentCoroutineContext().ensureActive()
            DataResult.Error(error = mapExceptionToAppError(e))
        }
    }
}