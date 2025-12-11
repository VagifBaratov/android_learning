package io.mmaltsev.vkeducation.presentation.applist

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import io.mmaltsev.vkeducation.presentation.appdetails.AppDetailsError
import io.mmaltsev.vkeducation.presentation.appdetails.AppDetailsLoading
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.hilt.navigation.compose.hiltViewModel
import io.mmaltsev.vkeducation.R
import kotlinx.coroutines.flow.Flow

@Composable
fun AppListScreen(navController: NavController) {
    val viewModel = hiltViewModel<AppListViewModel>()
    val state by viewModel.state.collectAsState()
    val events = viewModel.events
    val appIds = List(15){"fa2e31b8-1234-4cf7-9914-108a170a1b01"}
    val snackbarHostState = remember { SnackbarHostState() }

    ObserveEvents(
        events = events,
        snackbarHostState = snackbarHostState,
    )

    Scaffold(
        snackbarHost = {
            SnackbarHost(snackbarHostState)
        },
        modifier = Modifier.background(MaterialTheme.colorScheme.surface)
    ) { contentPadding ->
        when (val currentState = state) {
            is AppListState.Loading -> {
                AppDetailsLoading(
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                        .padding(contentPadding),
                )
            }

            is AppListState.Error -> {
                AppDetailsError(
                    onRefreshClick = { viewModel.getAppsDetails(appIds) },
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                        .padding(contentPadding),
                )
            }

            is AppListState.Content -> {
                AppListContent(
                    content = currentState,
                    onAppClick = { appId ->
                        navController.navigate("app_details/$appId")},
                    modifier = Modifier
                        .fillMaxSize()
                        .safeDrawingPadding()
                )
            }
        }
    }
    viewModel.getAppsDetails(appIds)
}

@Composable
private fun ObserveEvents(
    events: Flow<AppListEvent>,
    snackbarHostState: SnackbarHostState,
) {
    val underDevelopementText = stringResource(R.string.under_development)

    LaunchedEffect(Unit) {
        events.collect { event ->
            when (event) {
                is AppListEvent.UnderDevelopment -> {
                    snackbarHostState.showSnackbar(underDevelopementText)
                }
            }
        }
    }
}
