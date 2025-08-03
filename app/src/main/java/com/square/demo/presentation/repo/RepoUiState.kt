package com.nic.demo.presentation.repo

import com.nic.demo.domain.model.GithubRepo


data class RepoUiState(
    val isLoading: Boolean = false,
    val repos: List<GithubRepo> = emptyList(),
    val error: String? = null
)