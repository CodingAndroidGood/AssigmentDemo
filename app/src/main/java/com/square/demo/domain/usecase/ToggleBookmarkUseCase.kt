package com.nic.demo.domain.usecase

import com.nic.demo.domain.model.GithubRepo
import com.nic.demo.domain.repository.RepoRepository

class ToggleBookmarkUseCase(
    private val repository: RepoRepository
) {
    suspend operator fun invoke(repo: GithubRepo) {
        repository.toggleBookmark(repo)
    }
}