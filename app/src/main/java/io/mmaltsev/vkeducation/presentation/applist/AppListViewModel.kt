package io.mmaltsev.vkeducation.presentation.applist

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import io.mmaltsev.vkeducation.domain.appdetails.AppDetails
import io.mmaltsev.vkeducation.domain.appdetails.GetAppDetailsUseCase
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.Channel.Factory.BUFFERED
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppListViewModel @Inject constructor(
    private val getAppDetailsUseCase: GetAppDetailsUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow<AppListState>(AppListState.Loading)
    val state = _state.asStateFlow()

    private val _events = Channel<AppListEvent>(BUFFERED)
    val events = _events.receiveAsFlow()

    fun showUnderDevelopmentMessage() {
        viewModelScope.launch {
            _events.send(AppListEvent.UnderDevelopment)
        }
    }

    fun getAppsDetails(appIds: List<String>) {
        viewModelScope.launch {
            _state.value = AppListState.Loading

            try {
                val appDetailsList = mutableListOf<AppDetails>()

                val deferredResults = appIds.map { appId ->
                    async {
                        getAppDetailsUseCase(appId).first()
                    }
                }
                val appDetailsListFromFlows = deferredResults.awaitAll()

                appDetailsList.addAll(appDetailsListFromFlows)

                _state.value = AppListState.Content(
                    appsDetails = appDetailsList
                )
            } catch (e: Exception) {
                _state.value = AppListState.Error
                Log.d("HOHOHO", "ERROR $e")
            }
        }
    }

}