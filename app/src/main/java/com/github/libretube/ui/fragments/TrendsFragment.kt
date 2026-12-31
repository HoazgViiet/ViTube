package com.github.libretube.ui.fragments

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import android.view.View
import androidx.core.os.bundleOf
import androidx.core.view.isGone
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.github.libretube.R
import com.github.libretube.api.MediaServiceRepository
import com.github.libretube.api.TrendingCategory
import com.github.libretube.constants.IntentData
import com.github.libretube.constants.PreferenceKeys
import com.github.libretube.databinding.FragmentTrendsBinding
import com.github.libretube.databinding.FragmentTrendsContentBinding
import com.github.libretube.extensions.serializable
import com.github.libretube.helpers.PreferenceHelper
import com.github.libretube.ui.adapters.VideoCardsAdapter
import com.github.libretube.ui.base.DynamicLayoutManagerFragment
import com.github.libretube.ui.models.ContentLoadState
import com.github.libretube.ui.models.LoadFailureKind
import com.github.libretube.ui.models.TrendsViewModel
import com.google.android.material.tabs.TabLayoutMediator
import kotlinx.coroutines.launch

class TrendsFragment : Fragment(R.layout.fragment_trends) {
    private var _binding: FragmentTrendsBinding? = null
    private val binding get() = _binding!!
    private var tabMediator: TabLayoutMediator? = null

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentTrendsBinding.bind(view)
        val categories = MediaServiceRepository.instance.getTrendingCategories()
        binding.pager.adapter = TrendsAdapter(this, categories)
        binding.tabLayout.isGone = categories.size <= 1
        binding.trendingRegion.isGone = true
        tabMediator = TabLayoutMediator(binding.tabLayout, binding.pager) { tab, position ->
            tab.text = getString(categories[position].titleRes)
        }.also { it.attach() }

        val initialCategory = categories.firstOrNull {
            it.name == PreferenceHelper.getString(PreferenceKeys.TRENDING_CATEGORY, TrendingCategory.MUSIC.name)
        }
        if (initialCategory != null) {
            binding.pager.setCurrentItem(categories.indexOf(initialCategory), false)
        }
    }

    override fun onDestroyView() {
        tabMediator?.detach()
        tabMediator = null
        _binding?.pager?.adapter = null
        _binding = null
        super.onDestroyView()
    }

    companion object {
        fun showChangeRegionDialog(context: Context, onPositiveButtonClick: () -> Unit) {
            onPositiveButtonClick()
        }
    }
}

class TrendsAdapter(fragment: Fragment, private val categories: List<TrendingCategory>) :
    FragmentStateAdapter(fragment) {
    private val fragments: MutableList<TrendsContentFragment?> =
        MutableList(categories.size) { null }

    override fun createFragment(position: Int): Fragment {
        val trendContentFragment = TrendsContentFragment().apply {
            arguments = bundleOf(IntentData.category to categories[position])
        }
        fragments[position] = trendContentFragment
        return trendContentFragment
    }

    override fun getItemCount(): Int = categories.size

    fun getFragmentAt(position: Int): TrendsContentFragment? = fragments[position]
}

class TrendsContentFragment : DynamicLayoutManagerFragment(R.layout.fragment_trends_content) {
    private var _binding: FragmentTrendsContentBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TrendsViewModel by activityViewModels()

    private var _category: TrendingCategory? = null
    private val category get() = _category!!

    override fun setLayoutManagers(gridItems: Int) {
        _binding?.recview?.layoutManager = GridLayoutManager(context, gridItems)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        _binding = FragmentTrendsContentBinding.bind(view)
        super.onViewCreated(view, savedInstanceState)
        _category = requireArguments().serializable<TrendingCategory>(IntentData.category)!!

        val adapter = VideoCardsAdapter()
        binding.recview.adapter = adapter
        viewModel.trendingStates.observe(viewLifecycleOwner) { stateMap ->
            when (val state = stateMap[category] ?: ContentLoadState.Idle) {
                ContentLoadState.Idle -> Unit
                ContentLoadState.Loading -> toggleLoadingIndicator(true)
                is ContentLoadState.Content -> {
                    toggleLoadingIndicator(false)
                    binding.contentState.isGone = true
                    binding.recview.isVisible = true
                    adapter.submitList(state.value) {
                        _binding?.recview?.layoutManager?.onRestoreInstanceState(
                            viewModel.getScrollState(category)
                        )
                    }
                }
                ContentLoadState.Empty -> showContentState(R.string.content_empty_vietnam, adapter)
                is ContentLoadState.Error -> showContentState(
                    if (state.kind == LoadFailureKind.TIMEOUT) {
                        R.string.content_request_timeout
                    } else {
                        R.string.content_load_failed
                    },
                    adapter
                )
            }
        }

        binding.contentStateRetry.setOnClickListener { refreshTrending() }
        binding.homeRefresh.isEnabled = true
        binding.homeRefresh.setOnRefreshListener { refreshTrending() }
        binding.recview.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrollStateChanged(recyclerView: RecyclerView, newState: Int) {
                super.onScrollStateChanged(recyclerView, newState)
                if (newState == RecyclerView.SCROLL_STATE_IDLE &&
                    viewModel.trendingStates.value.orEmpty()[category] is ContentLoadState.Content
                ) {
                    viewModel.saveScrollState(category, recyclerView.layoutManager?.onSaveInstanceState())
                }
            }
        })

        // One entry point, tied to the view lifecycle. Do not start a second
        // request in onViewCreated or load a hidden ViewPager page eagerly.
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.RESUMED) {
                viewModel.ensureTrending(requireContext(), category)
            }
        }
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        _binding?.recview?.layoutManager?.onRestoreInstanceState(viewModel.getScrollState(category))
    }

    override fun onDestroyView() {
        if (_category != null &&
            viewModel.trendingStates.value.orEmpty()[category] is ContentLoadState.Content
        ) {
            viewModel.saveScrollState(category, _binding?.recview?.layoutManager?.onSaveInstanceState())
        }
        _binding?.recview?.adapter = null
        _binding = null
        super.onDestroyView()
    }

    private fun toggleLoadingIndicator(show: Boolean) {
        binding.recview.alpha = if (show) 0.3f else 1.0f
        binding.progressBar.isGone = !show
        if (show) binding.contentState.isGone = true else binding.homeRefresh.isRefreshing = false
    }

    private fun showContentState(messageRes: Int, adapter: VideoCardsAdapter) {
        toggleLoadingIndicator(false)
        adapter.submitList(emptyList())
        binding.recview.isGone = true
        binding.contentStateMessage.setText(messageRes)
        binding.contentState.isVisible = true
    }

    fun refreshTrending() {
        viewModel.fetchTrending(requireContext(), category)
    }
}
