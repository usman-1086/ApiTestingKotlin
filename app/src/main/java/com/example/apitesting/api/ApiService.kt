package com.example.apitesting.api

import com.example.apitesting.models.PostModel
import retrofit2.Response
import retrofit2.http.GET

interface  ApiService{

    @GET("posts")
    suspend fun getPosts() : Response<List<PostModel>>

}