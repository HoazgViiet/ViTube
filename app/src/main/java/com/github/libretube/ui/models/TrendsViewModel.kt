package com.github.libretube.ui.models

import android.content.Context
import android.os.Parcelable
import android.util.Log
import androidx.annotation.MainThread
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
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class TrendsViewModel : ViewModel() {
    data class TrendingStreams(val region: String, val streams: List<StreamItem>)

    val trendingVideos = MutableLiveData<Map<TrendingCategory, TrendingStreams>>()
    val trendingStates = MutableLiveData<Map<TrendingCategory, ContentLoadState<List<StreamItem>>>>(emptyMap())

    private val categoryJobs = mutableMapOf<TrendingCategory, Job>()
    private val requestRegions = mutableMapOf<TrendingCategory, String>()
    private val scrollStates = mutableMapOf<TrendingCategory, Parcelable?>()

    @MainThread
    fun getScrollState(category: TrendingCategory): Parcelable? = scrollStates[category]

    @MainThread
    fun saveScrollState(category: TrendingCategory, state: Parcelable?) {
        scrollStates[category] = state
    }

    /** Resume a screen without duplicating an in-flight request or losing its cache. */
    @MainThread
    fun ensureTrending(context: Context, category: TrendingCategory) {
        val region = PreferenceHelper.getTrendingRegion(context)
        if (categoryJobs[category]?.isActive == true && requestRegions[category] == region) return
        val cached = trendingVideos.value.orEmpty()[category]
        if (cached != null && cached.region == region &&
            trendingStates.value.orEmpty()[category] !is ContentLoadState.Error
        ) {
            setStreamsForCategory(category, cached)
            val streams = trendingVideos.value.orEmpty()[category]?.streams.orEmpty()
            setLoadState(category, if (streams.isEmpty()) ContentLoadState.Empty else ContentLoadState.Content(streams))
            return
        }
        fetchTrending(context, category)
    }

    /** Explicit refresh cancels only the previous request for this category. */
    @MainThread
    fun fetchTrending(context: Context, category: TrendingCategory) {
        categoryJobs[category]?.cancel()
        val region = PreferenceHelper.getTrendingRegion(context)
        requestRegions[category] = region
        setLoadState(category, ContentLoadState.Loading)
        categoryJobs[category] = viewModelScope.launch {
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
            ensureActive()
            when (result) {
                is ContentLoadState.Content -> setStreamsForCategory(
                    category, TrendingStreams(region, result.value)
                )
                ContentLoadState.Empty -> setStreamsForCategory(
                    category, TrendingStreams(region, emptyList())
                )
                ContentLoadState.Idle, ContentLoadState.Loading, is ContentLoadState.Error -> Unit
            }
            setLoadState(category, result)
        }
    }

    @MainThread
    private fun setLoadState(category: TrendingCategory, state: ContentLoadState<List<StreamItem>>) {
        // All mutations run on Main. postValue can coalesce maps and discard a
        // different category's update when two requests finish close together.
        trendingStates.value = trendingStates.value.orEmpty().toMutableMap().apply {
            put(category, state)
        }
    }

    @MainThread
    fun setStreamsForCategory(category: TrendingCategory, streams: TrendingStreams) {
        val hideShorts = DiscoveryFilter.hideShorts
        val filtered = streams.copy(
            streams = streams.streams.filter { DiscoveryFilter.allows(it.isShort, hideShorts) }
        )
        trendingVideos.value = trendingVideos.value.orEmpty().toMutableMap().apply {
            put(category, filtered)
        }
    }

    companion object {
        private const val REQUEST_TIMEOUT_MS = 20_000L
    }
}
