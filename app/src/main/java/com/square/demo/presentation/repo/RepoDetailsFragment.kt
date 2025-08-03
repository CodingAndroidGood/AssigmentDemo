package com.square.demo.presentation.repo

import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.square.demo.R
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class RepoDetailsFragment : Fragment(R.layout.fragment_repo_details) {

    private lateinit var viewModel: RepoDetailsViewModel

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val repoId = arguments?.getLong("repoId") ?: return

        viewModel = ViewModelProvider(
            this,
            RepoDetailsViewModelFactory(requireActivity().application, repoId)
        )[RepoDetailsViewModel::class.java]

        val nameText = view.findViewById<TextView>(R.id.textRepoName)
        val starsText = view.findViewById<TextView>(R.id.textStarCount)
        val bookmarkButton = view.findViewById<ImageButton>(R.id.buttonBookmark)

        // Collect repo data reactively
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.repo.collectLatest { repo ->
                repo?.let {
                    nameText.text = it.name
                    starsText.text = "⭐ ${it.stars} stars"

                }
            }
        }

        // Handle bookmark toggle
        bookmarkButton.setOnClickListener {
            viewModel.toggleBookmark()
        }
    }
}
