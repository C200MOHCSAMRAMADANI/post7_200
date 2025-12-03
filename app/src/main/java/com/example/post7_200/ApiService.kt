package com.example.post7_200

import com.example.post7_200.Book
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {
    @GET("en/books")
    fun getBooks(): Call<List<Book>>

}