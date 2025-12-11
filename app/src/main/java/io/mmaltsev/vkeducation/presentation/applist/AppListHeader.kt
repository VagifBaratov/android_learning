package io.mmaltsev.vkeducation.presentation.applist

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.mmaltsev.vkeducation.presentation.theme.VkEducationTheme

@Composable
fun AppListHeader(
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .padding(horizontal = 20.dp, vertical = 25.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            Icons.AutoMirrored.Filled.ExitToApp,
            null,
            Modifier
                .size(50.dp),
            tint = MaterialTheme.colorScheme.surface
        )
        Text(
            text = "ArrowStore",
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.surface
        )
        Spacer(modifier = Modifier.weight(1f))
        Icon(
            Icons.Default.Home,
            null,
            Modifier
                .size(45.dp),
            tint = MaterialTheme.colorScheme.surface
        )
    }
}


@Preview
@Composable
private fun Preview() {
    VkEducationTheme {
        AppListHeader(modifier = Modifier.fillMaxWidth())
    }
}