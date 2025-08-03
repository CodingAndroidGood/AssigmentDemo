package com.nic.demo.presentation.repo

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.demo.di.AppModule
import com.nic.demo.domain.usecase.GetReposUseCase
import com.nic.demo.domain.usecase.ToggleBookmarkUseCase
import com.square.demo.domain.usecase.RefreshReposUseCase

class RepoViewModelFactory(
    private val application: Application
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val getReposUseCase: GetReposUseCase = AppModule.provideGetReposUseCase(application)
        val toggleBookmarkUseCase: ToggleBookmarkUseCase = AppModule.provideToggleBookmarkUseCase(application)
        val refreshReposUseCase: RefreshReposUseCase = AppModule.provideRefreshReposUseCase(application)

        return RepoViewModel(
            getReposUseCase,
            toggleBookmarkUseCase,
            refreshReposUseCase
        ) as T
    }
}
