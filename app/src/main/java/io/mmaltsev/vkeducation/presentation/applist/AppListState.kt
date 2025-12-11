package io.mmaltsev.vkeducation.presentation.applist

import androidx.compose.runtime.Immutable
import io.mmaltsev.vkeducation.domain.appdetails.AppDetails

@Immutable
sealed interface AppListState {
    data object Error : AppListState
    data object Loading : AppListState
    data class Content(
        val appsDetails: List<AppDetails>
    ) : AppListState
}