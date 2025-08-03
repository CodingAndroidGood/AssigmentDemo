package com.nic.demo.data.repository


import com.nic.demo.data.api.GithubApi
import com.nic.demo.data.db.RepoDao
import com.nic.demo.data.mapper.toDomain
import com.nic.demo.data.mapper.toEntity
import com.nic.demo.domain.model.GithubRepo
import com.nic.demo.domain.repository.RepoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RepoRepositoryImpl(
    private val api: GithubApi? = null,
    private val dao: RepoDao
) : RepoRepository {

    override fun getRepos(): Flow<List<GithubRepo>> {
        return dao.getAll().map { list -> list.map { it.toDomain() } }
    }



    override suspend fun toggleBookmark(repo: GithubRepo) {
        val updated = repo.toEntity().copy(isBookmarked = !repo.isBookmarked)
        dao.update(updated)
    }
    override suspend fun refreshRepos() {
        try {
            val remoteRepos = api?.getRepos() // Call API
            val entities = remoteRepos?.map { it.toEntity() }
            if (entities != null) {
                dao.insertAll(entities)
            } // Save to DB
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun getRepoById(id: Long): Flow<GithubRepo?> {
        return dao.getRepoById(id).map { it?.toDomain() }
    }

}
