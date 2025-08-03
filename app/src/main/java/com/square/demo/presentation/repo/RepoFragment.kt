package com.nic.demo.presentation.repo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController

import androidx.recyclerview.widget.LinearLayoutManager
import com.nic.demo.presentation.common.BaseFragment
import com.square.demo.R
import com.square.demo.databinding.FragmentRepoListBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class RepoFragment : BaseFragment<FragmentRepoListBinding>(0) {

    private val viewModel: RepoViewModel by lazy {
        ViewModelProvider(this, RepoViewModelFactory(requireActivity().application))[RepoViewModel::class.java]
    }
    private lateinit var adapter: RepoAdapter

    override fun bindView(inflater: LayoutInflater, container: ViewGroup?): FragmentRepoListBinding {
        return FragmentRepoListBinding.inflate(inflater, container, false)
    }

    override fun setupUi() {
        adapter = RepoAdapter(
            onItemClick = { repoId ->
                val bundle = Bundle().apply {
                    putLong("repo_id", repoId)
                }
                // ✅ Use the NavController from the Fragment's view
                findNavController().navigate(R.id.repoDetailsFragment, bundle)
            },
            onBookmarkClick = { repo ->
                viewModel.onBookmarkClick(repo)
            }
        )


        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }

    override fun observeViewModel() {
        lifecycleScope.launch {
            viewModel.uiState.collectLatest { state ->
                if (state.error != null) {

                } else {
                    adapter.submitList(state.repos)
                }
            }
        }
    }
}