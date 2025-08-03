package com.nic.demo.data.mapper


import com.nic.demo.data.db.GithubRepoEntity
import com.nic.demo.data.model.GithubRepoDto
import com.nic.demo.domain.model.GithubRepo

fun GithubRepoDto.toEntity() = GithubRepoEntity(
    id = id,
    name = name,
    description = description,
    stars = stars,
    language = language,
    url = url
)

fun GithubRepoEntity.toDomain() = GithubRepo(
    id = id,
    name = name,
    description = description,
    stars = stars,
    language = language,
    url = url,
    isBookmarked = isBookmarked
)

fun GithubRepo.toEntity() = GithubRepoEntity(
    id = id,
    name = name,
    description = description,
    stars = stars,
    language = language,
    url = url,
    isBookmarked = isBookmarked
)
