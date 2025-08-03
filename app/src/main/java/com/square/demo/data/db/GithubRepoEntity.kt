package com.nic.demo.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "repos")
data class GithubRepoEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val description: String?,
    val stars: Int,
    val language: String?,
    val url: String,
    val isBookmarked: Boolean = false
)