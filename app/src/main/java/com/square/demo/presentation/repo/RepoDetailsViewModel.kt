package com.square.demo.presentation.repo

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nic.demo.domain.model.GithubRepo
import com.nic.demo.domain.usecase.ToggleBookmarkUseCase
import com.square.demo.domain.usecase.GetRepoByIdUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch

class RepoDetailsViewModel(
    repoId: Long,
    private val getRepoByIdUseCase: GetRepoByIdUseCase,
    private val toggleBookmarkUseCase: ToggleBookmarkUseCase
) : ViewModel() {

    val repo: StateFlow<GithubRepo?> = getRepoByIdUseCase(repoId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun toggleBookmark() {
        repo.value?.let {
            viewModelScope.launch {
                toggleBookmarkUseCase(it)
            }
        }
    }
}