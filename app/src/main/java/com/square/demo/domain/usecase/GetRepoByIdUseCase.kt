package com.square.demo.domain.usecase

import com.nic.demo.domain.model.GithubRepo
import com.nic.demo.domain.repository.RepoRepository
import kotlinx.coroutines.flow.Flow

class GetRepoByIdUseCase(private val repository: RepoRepository) {
    operator fun invoke(id: Long): Flow<GithubRepo?> = repository.getRepoById(id)
}