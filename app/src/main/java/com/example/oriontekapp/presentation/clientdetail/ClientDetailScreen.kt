package com.example.oriontekapp.presentation.clientdetail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.PinDrop
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.oriontekapp.presentation.clientdetail.viewmodel.ClientDetailViewModel
import com.example.oriontekapp.presentation.components.AddressBottomSheet
import com.example.oriontekapp.presentation.components.AddressItem
import com.example.oriontekapp.presentation.components.ConfirmDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClientDetailScreen(
    clientId: Long,
    onNavigateBack: () -> Unit,
    onNavigateToEdit: (Long) -> Unit,
    onClientDeleted: () -> Unit,
    viewModel: ClientDetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val bottomSheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    LaunchedEffect(clientId) {
        viewModel.loadClient(clientId)
    }

    LaunchedEffect(uiState.clientDeleted) {
        if (uiState.clientDeleted) onClientDeleted()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        when {
                            uiState.isLoading -> "Cargando..."
                            uiState.client != null -> uiState.client!!.name
                            else -> "Cliente"
                        }
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                },
                actions = {
                    uiState.client?.let {
                        IconButton(onClick = { onNavigateToEdit(it.id) }) {
                            Icon(Icons.Filled.Edit, contentDescription = "Editar cliente")
                        }
                        IconButton(onClick = viewModel::requestDeleteClient) {
                            Icon(
                                Icons.Filled.Delete,
                                contentDescription = "Eliminar cliente",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = viewModel::openAddAddress,
                icon = { Icon(Icons.Filled.Add, contentDescription = null) },
                text = { Text("Agregar dirección") }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            when {
                uiState.isLoading -> CircularProgressIndicator(
                    modifier = Modifier.align(Alignment.Center)
                )
                uiState.client == null -> Text(
                    text = "Cliente no encontrado",
                    modifier = Modifier.align(Alignment.Center)
                )
                else -> {
                    val client = uiState.client!!
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Email,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = client.email,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        item {
                            HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                            Text(
                                text = "Direcciones",
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.padding(bottom = 4.dp)
                            )
                        }
                        if (client.addresses.isEmpty()) {
                            item {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 32.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.PinDrop,
                                        contentDescription = null,
                                        modifier = Modifier.size(48.dp),
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
                                    )
                                    Text(
                                        text = "Sin direcciones registradas",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Text(
                                        text = "Toca \"Agregar dirección\" para añadir una",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                                    )
                                }
                            }
                        } else {
                            items(client.addresses, key = { it.id }) { address ->
                                AddressItem(
                                    address = address,
                                    onEdit = { viewModel.openEditAddress(address) },
                                    onDelete = { viewModel.requestDeleteAddress(address) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (uiState.showBottomSheet) {
        uiState.client?.let { client ->
            AddressBottomSheet(
                sheetState = bottomSheetState,
                initialAddress = uiState.bottomSheetAddress,
                clientId = client.id,
                onSave = viewModel::saveAddress,
                onDismiss = viewModel::dismissBottomSheet
            )
        }
    }

    if (uiState.showDeleteClientDialog) {
        uiState.client?.let { client ->
            ConfirmDialog(
                title = "Eliminar cliente",
                message = "¿Eliminar a ${client.name}? También se eliminarán todas sus direcciones.",
                onConfirm = viewModel::confirmDeleteClient,
                onDismiss = viewModel::dismissDeleteClient
            )
        }
    }

    uiState.addressToDelete?.let { address ->
        ConfirmDialog(
            title = "Eliminar dirección",
            message = "¿Eliminar la dirección en ${address.street}?",
            onConfirm = viewModel::confirmDeleteAddress,
            onDismiss = viewModel::dismissDeleteAddress
        )
    }
}
