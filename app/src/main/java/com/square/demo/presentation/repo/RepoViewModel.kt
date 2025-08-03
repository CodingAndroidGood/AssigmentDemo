package com.nic.demo.presentation.repo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nic.demo.domain.model.GithubRepo
import com.nic.demo.domain.usecase.GetReposUseCase
import com.nic.demo.domain.usecase.ToggleBookmarkUseCase
import com.square.demo.domain.usecase.RefreshReposUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RepoViewModel(
    private val getReposUseCase: GetReposUseCase,
    private val toggleBookmarkUseCase: ToggleBookmarkUseCase,
    private val ref: RefreshReposUseCase

) : ViewModel() {

    private val _uiState = MutableStateFlow(RepoUiState(isLoading = true))
    val uiState: StateFlow<RepoUiState> = _uiState

    init {
        loadRepos()
    }

    private fun loadRepos() {
        viewModelScope.launch {
            try {
                _uiState.value = RepoUiState(isLoading = true)

                // 🔁 Call API and insert into Room
                ref()

                // ✅ Now listen to Room
                getReposUseCase().collect { repos ->
                    _uiState.value = RepoUiState(repos = repos)
                }
            } catch (e: Exception) {
                _uiState.value = RepoUiState(error = "Error: ${e.message}")
            }
        }
    }

    fun onBookmarkClick(repo: GithubRepo) {
        viewModelScope.launch {
            toggleBookmarkUseCase(repo)
        }
    }
}