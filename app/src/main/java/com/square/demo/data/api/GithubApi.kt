package com.nic.demo.data.api

import com.nic.demo.data.model.GithubRepoDto
import retrofit2.http.GET
import retrofit2.http.Query

interface GithubApi {

    @GET("users/square/repos")
    suspend fun getRepos(
        @Query("page") page: Int = 1,
        @Query("per_page") perPage: Int = 20
    ): List<GithubRepoDto>
}