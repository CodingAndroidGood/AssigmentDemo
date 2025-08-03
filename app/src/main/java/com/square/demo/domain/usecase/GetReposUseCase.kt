package com.nic.demo.domain.usecase


import com.nic.demo.domain.model.GithubRepo
import com.nic.demo.domain.repository.RepoRepository
import kotlinx.coroutines.flow.Flow

class GetReposUseCase(
    private val repository: RepoRepository
) {
    operator fun invoke(): Flow<List<GithubRepo>> {
        return repository.getRepos()
    }
}