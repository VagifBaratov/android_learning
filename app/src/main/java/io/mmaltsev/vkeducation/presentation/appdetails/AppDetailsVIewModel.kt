package io.mmaltsev.vkeducation.presentation.appdetails

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import io.mmaltsev.vkeducation.domain.appdetails.GetAppDetailsUseCase
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.channels.Channel.Factory.BUFFERED
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AppDetailsViewModel @Inject constructor(
    private val getAppDetailsUseCase: GetAppDetailsUseCase,
) : ViewModel() {

    private val _state = MutableStateFlow<AppDetailsState>(AppDetailsState.Loading)
    val state = _state.asStateFlow()

    private val _events = Channel<AppDetailsEvent>(BUFFERED)
    val events = _events.receiveAsFlow()

    private val _isInstalling = MutableStateFlow(false)
    val isInstalling = _isInstalling.asStateFlow()

    private val _isInstalled = MutableStateFlow(false)
    val isInstalled = _isInstalled.asStateFlow()

    fun showUnderDevelopmentMessage() {
        viewModelScope.launch {
            _events.send(AppDetailsEvent.UnderDevelopment)
        }
    }

    fun collapseDescription() {
        _state.update { currentState ->
            if (currentState is AppDetailsState.Content) {
                currentState.copy(descriptionCollapsed = !currentState.descriptionCollapsed)
            } else {
                currentState
            }
        }
    }

    fun getAppDetails(appId: String) {
        viewModelScope.launch {
            _state.value = AppDetailsState.Loading

            getAppDetailsUseCase(appId).catch { e ->
                _state.value = AppDetailsState.Error
                Log.d("HOHOHO", "ERROR $e")
            }.collect { appDetails ->
                _state.value = AppDetailsState.Content(
                    appDetails = appDetails,
                    descriptionCollapsed = false
                )
            }
        }
    }

    fun onInstallClick() {
        viewModelScope.launch {
            _isInstalling.value = true

            delay(2000)

            _isInstalling.value = false
            _isInstalled.value = true
        }
    }

    fun onDeleteClick() {
        viewModelScope.launch {
            _isInstalling.value = true

            delay(2000)

            _isInstalling.value = false
            _isInstalled.value = false
        }
    }

}