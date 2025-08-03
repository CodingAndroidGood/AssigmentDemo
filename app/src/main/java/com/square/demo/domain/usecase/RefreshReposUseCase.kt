package com.square.demo.domain.usecase

import com.nic.demo.domain.repository.RepoRepository

class RefreshReposUseCase(
    private val repository: RepoRepository
) {
    suspend operator fun invoke() {
        repository.refreshRepos()
    }
}