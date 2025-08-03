package com.nic.demo.data.db

import androidx.room.*
import com.nic.demo.domain.model.GithubRepo
import kotlinx.coroutines.flow.Flow

@Dao
interface RepoDao {
    @Query("SELECT * FROM repos ORDER BY stars DESC")
    fun getAll(): Flow<List<GithubRepoEntity>>

    @Query("SELECT * FROM repos WHERE isBookmarked = 1")
    fun getBookmarked(): Flow<List<GithubRepoEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(repos: List<GithubRepoEntity>)

    @Update
    suspend fun update(repo: GithubRepoEntity)

    @Query("SELECT * FROM repos WHERE id = :id")
    fun getRepoById(id: Long): Flow<GithubRepoEntity?> // ✅ FIXED
}