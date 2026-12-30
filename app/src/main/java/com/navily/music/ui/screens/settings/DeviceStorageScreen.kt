package com.navily.music.ui.screens.settings

import com.navily.music.ui.components.PageHeader
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.composables.icons.lucide.R
import com.navily.music.ui.components.AppDialog
import com.navily.music.ui.components.PillStyle
import com.navily.music.R as AppR
import com.navily.music.data.device.DeviceFileEntry
import com.navily.music.ui.components.EmptyState
import com.navily.music.ui.components.PressDepthIconButton
import com.navily.music.ui.screens.onboarding.PairingViewModel
import com.navily.music.ui.navigation.AppBackHandler
import com.navily.music.ui.util.tapScale

@Composable
fun DeviceStorageScreen(
    pairingViewModel: PairingViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    listBottomPadding: Dp = 0.dp
) {
    var currentPath by remember { mutableStateOf("") }
    var entries by remember { mutableStateOf<List<DeviceFileEntry>?>(null) }
    var isLoading by remember { mutableStateOf(true) }
    var pendingDelete by remember { mutableStateOf<DeviceFileEntry?>(null) }
    var latestRequestId by remember { mutableStateOf(0) }

    fun load(path: String) {
        isLoading = true
        val requestId = ++latestRequestId
        pairingViewModel.listDeviceFiles(path) { result ->
            if (requestId == latestRequestId && path == currentPath) {
                entries = result
                isLoading = false
            }
        }
    }

    LaunchedEffect(currentPath) { load(currentPath) }
    fun openParent() {
        currentPath = currentPath.substringBeforeLast('/', "")
    }
    AppBackHandler(enabled = currentPath.isNotEmpty(), onBack = ::openParent)

    Column(modifier = modifier.fillMaxSize()) {
        PageHeader(
            stringResource(AppR.string.device_storage_title),
            onBack = { if (currentPath.isEmpty()) onBack() else openParent() },
            subtitle = currentPath.ifEmpty { "/" }
        )

        when {
            isLoading -> Box(modifier = Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = MaterialTheme.colorScheme.tertiary)
            }
            entries.isNullOrEmpty() -> EmptyState(
                iconRes = R.drawable.lucide_ic_folder,
                title = stringResource(AppR.string.device_storage_empty_title),
                message = stringResource(AppR.string.device_storage_empty_message),
                modifier = Modifier.weight(1f)
            )
            else -> LazyColumn(modifier = Modifier.weight(1f), contentPadding = PaddingValues(bottom = listBottomPadding)) {
                items(entries.orEmpty(), key = { it.path }) { entry ->
                    DeviceFileRow(
                        entry = entry,
                        onClick = { if (entry.isDirectory) currentPath = entry.path },
                        onDelete = { pendingDelete = entry }
                    )
                }
            }
        }
    }

    pendingDelete?.let { entry ->
        AppDialog(
            title = stringResource(AppR.string.device_storage_delete_title, entry.name),
            message = stringResource(AppR.string.device_storage_delete_message),
            onDismiss = { pendingDelete = null },
            dismissLabel = stringResource(AppR.string.action_cancel),
            confirmLabel = stringResource(AppR.string.action_delete),
            confirmStyle = PillStyle.DESTRUCTIVE,
            onConfirm = {
                pairingViewModel.deleteDeviceFile(entry.path) { load(currentPath) }
                pendingDelete = null
            }
        )
    }
}

@Composable
private fun DeviceFileRow(entry: DeviceFileEntry, onClick: () -> Unit, onDelete: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().tapScale(onClick).padding(horizontal = 24.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(if (entry.isDirectory) R.drawable.lucide_ic_folder else R.drawable.lucide_ic_music),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.secondary,
            modifier = Modifier.size(20.dp)
        )
        Spacer(Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(entry.name, style = MaterialTheme.typography.bodyLarge, maxLines = 1, overflow = TextOverflow.Ellipsis)
            if (!entry.isDirectory) {
                Text(formatFileBytes(entry.sizeBytes), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        PressDepthIconButton(
            iconRes = R.drawable.lucide_ic_trash_2,
            contentDescription = stringResource(AppR.string.action_delete),
            onClick = onDelete
        )
    }
}

private fun formatFileBytes(bytes: Long): String = when {
    bytes >= 1024 * 1024 * 1024 -> "%.1f GB".format(bytes / (1024.0 * 1024 * 1024))
    bytes >= 1024 * 1024 -> "%.0f MB".format(bytes / (1024.0 * 1024))
    else -> "%.0f KB".format(bytes / 1024.0)
}
