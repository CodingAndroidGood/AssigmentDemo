package com.nic.demo.domain.repository

import com.nic.demo.domain.model.GithubRepo
import kotlinx.coroutines.flow.Flow

interface RepoRepository {
    fun getRepos(): Flow<List<GithubRepo>>
    suspend fun toggleBookmark(repo: GithubRepo)
    suspend fun refreshRepos()
    fun getRepoById(id: Long): Flow<GithubRepo?>


}