package com.square.demo.presentation.repo

import android.app.Application
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nic.demo.data.db.AppDatabase
import com.nic.demo.data.repository.RepoRepositoryImpl
import com.nic.demo.di.AppModule
import com.nic.demo.domain.usecase.ToggleBookmarkUseCase
import com.square.demo.domain.usecase.GetRepoByIdUseCase

class RepoDetailsViewModelFactory(
    private val application: Application,
    private val repoId: Long
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val dao = AppDatabase.getInstance(application).repoDao()
        val api = AppModule.provideGithubApi() // <-- Use AppModule for consistency
        val repository = RepoRepositoryImpl(api = api, dao = dao)

        val getRepoByIdUseCase = GetRepoByIdUseCase(repository)
        val toggleBookmarkUseCase = ToggleBookmarkUseCase(repository)

        return RepoDetailsViewModel(
            repoId = repoId,
            getRepoByIdUseCase = getRepoByIdUseCase,
            toggleBookmarkUseCase = toggleBookmarkUseCase
        ) as T
    }
}
