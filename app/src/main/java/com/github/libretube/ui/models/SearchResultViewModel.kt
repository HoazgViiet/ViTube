package com.github.libretube.ui.models

import androidx.core.net.toUri
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.cachedIn
import androidx.paging.filter
import com.github.libretube.helpers.DiscoveryFilter
import com.github.libretube.ui.dialogs.ShareDialog
import com.github.libretube.ui.fragments.SearchResultFragmentArgs
import com.github.libretube.ui.models.sources.SearchPagingSource
import com.github.libretube.util.TextUtils
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map

class SearchResultViewModel(savedStateHandle: SavedStateHandle) : ViewModel() {
    private val args = SearchResultFragmentArgs.fromSavedStateHandle(savedStateHandle)
    private val isDirectVideoLink = TextUtils.getVideoIdFromUri(args.query.toUri()) != null

    // parse search URLs from YouTube entered in the search bar
    private val searchQuery = TextUtils.getVideoIdFromUri(args.query.toUri())?.let { videoId ->
        "${ShareDialog.YOUTUBE_FRONTEND_URL}/watch?v=$videoId"
    } ?: args.query

    private val filterMutableData = MutableStateFlow("all")

    val searchSuggestion = MutableLiveData<Pair<String, Boolean>?>()

    @OptIn(ExperimentalCoroutinesApi::class)
    val searchResultsFlow = filterMutableData.flatMapLatest {
        Pager(
            PagingConfig(pageSize = 20, enablePlaceholders = false),
            pagingSourceFactory = {
                SearchPagingSource(searchQuery, it) { suggestion ->
                    searchSuggestion.postValue(suggestion)
                }
            }
        ).flow
    }
        .map { page ->
            val hideShorts = DiscoveryFilter.hideShorts
            page.filter { isDirectVideoLink || DiscoveryFilter.allows(it.isShort, hideShorts) }
        }
        .cachedIn(viewModelScope)

    fun setFilter(filter: String) {
        filterMutableData.value = filter
    }
}
