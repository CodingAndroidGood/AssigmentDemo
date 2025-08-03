package com.nic.demo.presentation.repo

import android.os.Bundle
import android.view.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.square.demo.R
import com.square.demo.databinding.FragmentRepoListBinding
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class RepoListFragment : Fragment() {

    private var _binding: FragmentRepoListBinding? = null
    private val binding get() = _binding!!

    private val viewModel: RepoViewModel by lazy {
        ViewModelProvider(this, RepoViewModelFactory(requireActivity().application))
            .get(RepoViewModel::class.java)
    }

    private lateinit var repoAdapter: RepoAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRepoListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        repoAdapter = RepoAdapter(
            onItemClick = { repoId ->
                val bundle = Bundle().apply {
                    putLong("repoId", repoId)
                }
                findNavController().navigate(R.id.repoDetailsFragment, bundle)
            },
            onBookmarkClick = { repo ->
                viewModel.onBookmarkClick(repo)
            }
        )

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = repoAdapter
        }

        lifecycleScope.launch {
            viewModel.uiState.collectLatest { state ->
                repoAdapter.submitList(state.repos)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
