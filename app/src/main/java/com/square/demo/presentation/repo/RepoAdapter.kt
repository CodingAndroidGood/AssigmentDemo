package com.nic.demo.presentation.repo

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import com.nic.demo.domain.model.GithubRepo
import com.square.demo.databinding.ItemRepoBinding

class RepoAdapter(
    private val onItemClick: (Long) -> Unit,                 // Add repoId click listener
    private val onBookmarkClick: (GithubRepo) -> Unit        // Bookmark click listener
) : ListAdapter<GithubRepo, RepoViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RepoViewHolder {
        val binding = ItemRepoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RepoViewHolder(binding, onItemClick, onBookmarkClick)
    }

    override fun onBindViewHolder(holder: RepoViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private object DiffCallback : DiffUtil.ItemCallback<GithubRepo>() {
        override fun areItemsTheSame(oldItem: GithubRepo, newItem: GithubRepo) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: GithubRepo, newItem: GithubRepo) = oldItem == newItem
    }
}
