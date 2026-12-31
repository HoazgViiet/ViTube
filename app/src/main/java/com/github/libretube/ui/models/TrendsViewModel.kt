package com.github.libretube.ui.models

import android.content.Context
import android.os.Parcelable
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.github.libretube.api.MediaServiceRepository
import com.github.libretube.api.TrendingCategory
import com.github.libretube.api.obj.StreamItem
import com.github.libretube.extensions.TAG
import com.github.libretube.helpers.DiscoveryFilter
import com.github.libretube.helpers.PreferenceHelper
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TrendsViewModel : ViewModel() {
    data class TrendingStreams(val region: String, val streams: List<StreamItem>)

    val trendingVideos = MutableLiveData<Map<TrendingCategory, TrendingStreams>>()
    val trendingStates = MutableLiveData<Map<TrendingCategory, ContentLoadState<List<StreamItem>>>>(emptyMap())
    var recyclerViewState: Parcelable? = null

    private var currentJob: Job? = null

    fun fetchTrending(context: Context, category: TrendingCategory) {
        // cancel previously started, still running requests as users can only see one tab at a time,
        // so it doesn't make sense to continue loading the previously seen (now hidden) tab data
        runCatching { currentJob?.cancel() }

        setLoadState(category, ContentLoadState.Loading)
        currentJob = viewModelScope.launch {
            val region = PreferenceHelper.getTrendingRegion(context)
            val result = loadContent(
                timeoutMillis = REQUEST_TIMEOUT_MS,
                request = {
                    withContext(Dispatchers.IO) {
                        val hideShorts = DiscoveryFilter.hideShorts
                        MediaServiceRepository.instance.getTrending(region, category)
                            .filter { DiscoveryFilter.allows(it.isShort, hideShorts) }
                    }
                },
                isEmpty = List<StreamItem>::isEmpty,
                onError = { Log.e(TAG(), "Trending request failed for $category", it) }
            )
            setLoadState(category, result)
            when (result) {
                is ContentLoadState.Content -> setStreamsForCategory(
                    category,
                    TrendingStreams(region, result.value)
                )
                ContentLoadState.Empty -> setStreamsForCategory(
                    category,
                    TrendingStreams(region, emptyList())
                )
                ContentLoadState.Idle, ContentLoadState.Loading, is ContentLoadState.Error -> Unit
            }
        }
    }

    private fun setLoadState(category: TrendingCategory, state: ContentLoadState<List<StreamItem>>) {
        trendingStates.postValue(trendingStates.value.orEmpty().toMutableMap().apply {
            put(category, state)
        })
    }

    fun setStreamsForCategory(category: TrendingCategory, streams: TrendingStreams) {
        val hideShorts = DiscoveryFilter.hideShorts
        val filtered = streams.copy(
            streams = streams.streams.filter { DiscoveryFilter.allows(it.isShort, hideShorts) }
        )
        val newState = trendingVideos.value.orEmpty()
            .toMutableMap()
            .apply {
                put(category, filtered)
            }
        trendingVideos.postValue(newState)
    }

    companion object {
        private const val REQUEST_TIMEOUT_MS = 20_000L
    }
}
