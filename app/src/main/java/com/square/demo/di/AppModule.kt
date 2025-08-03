package com.nic.demo.di

import android.app.Application
import androidx.room.Room
import com.nic.demo.data.api.GithubApi
import com.nic.demo.data.db.AppDatabase
import com.nic.demo.data.db.RepoDao
import com.nic.demo.data.repository.RepoRepositoryImpl
import com.nic.demo.domain.repository.RepoRepository
import com.nic.demo.domain.usecase.GetReposUseCase
import com.nic.demo.domain.usecase.ToggleBookmarkUseCase
import com.square.demo.domain.usecase.RefreshReposUseCase
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object AppModule {

    private var githubApi: GithubApi? = null
    private var appDatabase: AppDatabase? = null
    private var repoRepository: RepoRepository? = null

    fun provideGithubApi(): GithubApi {
        if (githubApi == null) {
            githubApi = Retrofit.Builder()
                .baseUrl("https://api.github.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build()
                .create(GithubApi::class.java)
        }
        return githubApi!!
    }

    fun provideDatabase(application: Application): AppDatabase {
        if (appDatabase == null) {
            appDatabase = Room.databaseBuilder(
                application,
                AppDatabase::class.java,
                "repo_db"
            ).fallbackToDestructiveMigration()
                .build()
        }
        return appDatabase!!
    }

    fun provideRepoDao(application: Application): RepoDao {
        return provideDatabase(application).repoDao()
    }

    fun provideRepoRepository(application: Application): RepoRepository {
        if (repoRepository == null) {
            val api = provideGithubApi()
            val dao = provideRepoDao(application)
            repoRepository = RepoRepositoryImpl(api, dao)
        }
        return repoRepository!!
    }

    fun provideGetReposUseCase(application: Application): GetReposUseCase {
        return GetReposUseCase(provideRepoRepository(application))
    }

    fun provideRefreshReposUseCase(application: Application): RefreshReposUseCase {
        return RefreshReposUseCase(provideRepoRepository(application))
    }

    fun provideToggleBookmarkUseCase(application: Application): ToggleBookmarkUseCase {
        return ToggleBookmarkUseCase(provideRepoRepository(application))
    }
}
