package com.example.rickyandmorty.network.util

import com.example.rickyandmorty.network.model.AppError
import com.example.rickyandmorty.network.model.DataResult
import io.ktor.client.HttpClient
import io.ktor.client.request.HttpRequestBuilder
import io.ktor.client.request.delete
import io.ktor.client.request.forms.MultiPartFormDataContent
import io.ktor.client.request.get
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.coroutines.CoroutineDispatcher
import okhttp3.Dispatcher

suspend inline fun <reified T> HttpClient.safeGet(
    url: String,
    dispatcher: CoroutineDispatcher,
    crossinline builder: HttpRequestBuilder. () -> Unit = {}
): DataResult<T, AppError> {
    return safeCall(dispatcher) {
        this.get(urlString = url) {
            contentType(type = ContentType.Application.Json)
            builder()
        }
    }
}

suspend inline fun <reified Body, reified Response> HttpClient.safePost(
    url: String,
    body: Body,
    dispatcher: CoroutineDispatcher,
    crossinline builder: HttpRequestBuilder. () -> Unit = {}
): DataResult<Response, AppError> {
    return safeCall(dispatcher) {
        this.post(urlString = url) {
            contentType(type = ContentType.Application.Json)
            setBody(body)
            builder()
        }
    }
}

suspend inline fun <reified Response> HttpClient.safePostMultipart(
    url: String,
    body: MultiPartFormDataContent,
    dispatcher: CoroutineDispatcher,
    crossinline builder: HttpRequestBuilder. () -> Unit = {}
): DataResult<Response, AppError> {
    return safeCall(dispatcher) {
        this.post(urlString = url) {
            setBody(body)
            builder()
        }
    }
}

suspend inline fun <reified Body, reified Response> HttpClient.safePut(
    url: String,
    body: Body,
    dispatcher: CoroutineDispatcher,
    crossinline builder: HttpRequestBuilder. () -> Unit = {}
): DataResult<Response, AppError> {
    return safeCall(dispatcher) {
        this.put(urlString = url) {
            contentType(type = ContentType.Application.Json)
            setBody(body)
            builder()
        }
    }
}

suspend inline fun <reified Body, reified Response> HttpClient.safePatch(
    url: String,
    body: Body,
    dispatcher: CoroutineDispatcher,
    crossinline builder: HttpRequestBuilder.() -> Unit = {}
): DataResult<Response, AppError> {
    return safeCall(dispatcher) {
        this.patch(urlString = url) {
            contentType(type = ContentType.Application.Json)
            setBody(body)
            builder()
        }
    }
}

suspend inline fun <reified Body, reified Response> HttpClient.safePatchMultipart(
    url: String,
    body: Body,
    dispatcher: CoroutineDispatcher,
    crossinline builder: HttpRequestBuilder. () -> Unit = {}
): DataResult<Response, AppError> {
    return safeCall(dispatcher) {
        this.patch(urlString = url) {
            setBody(body)
            builder()
        }
    }
}

suspend inline fun <reified Response> HttpClient.safeDelete(
    url: String,
    dispatcher: CoroutineDispatcher,
    crossinline builder: HttpRequestBuilder. () -> Unit = {}
): DataResult<Response, AppError> {
    return safeCall(dispatcher) {
        this.delete(urlString = url) {
            contentType(type = ContentType.Application.Json)
            builder()
        }
    }
}