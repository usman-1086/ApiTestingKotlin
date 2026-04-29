package com.example.apitesting.repositories

import com.example.apitesting.api.ApiService

class PostRepository(private val apiService: ApiService) {
    suspend fun getAllPosts() = apiService.getPosts()
}