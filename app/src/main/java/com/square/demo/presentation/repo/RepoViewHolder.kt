package com.nic.demo.presentation.repo

import androidx.recyclerview.widget.RecyclerView
import com.nic.demo.domain.model.GithubRepo
import com.square.demo.R
import com.square.demo.databinding.ItemRepoBinding

class RepoViewHolder(
    private val binding: ItemRepoBinding,
    private val onItemClick: (Long) -> Unit,
    private val onBookmarkClick: (GithubRepo) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    fun bind(repo: GithubRepo) {
        binding.repoName.text = repo.name
        binding.repoStars.text = repo.stars.toString()

        // Navigate on item click
        binding.root.setOnClickListener {
            onItemClick(repo.id.toLong())  // ✅ repo.id should be Long
        }

        // Bookmark toggle


        binding.bookmarkIcon.setOnClickListener {
            onBookmarkClick(repo)
        }
    }
}
