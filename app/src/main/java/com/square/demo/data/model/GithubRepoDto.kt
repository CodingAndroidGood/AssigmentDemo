package com.nic.demo.data.model

import com.google.gson.annotations.SerializedName


data class GithubRepoDto(
    val id: Int,
    val name: String,
    val description: String?,
    @SerializedName("stargazers_count") val stars: Int,
    val language: String?,
    @SerializedName("html_url") val url: String
)