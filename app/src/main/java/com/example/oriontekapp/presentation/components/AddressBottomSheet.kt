package com.example.oriontekapp.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SheetState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.example.oriontekapp.domain.model.Address

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddressBottomSheet(
    sheetState: SheetState,
    initialAddress: Address?,
    clientId: Long,
    onSave: (Address) -> Unit,
    onDismiss: () -> Unit
) {
    var street by rememberSaveable(initialAddress) { mutableStateOf(initialAddress?.street ?: "") }
    var city by rememberSaveable(initialAddress) { mutableStateOf(initialAddress?.city ?: "") }
    var country by rememberSaveable(initialAddress) { mutableStateOf(initialAddress?.country ?: "") }
    var streetError by rememberSaveable(initialAddress) { mutableStateOf<String?>(null) }
    var cityError by rememberSaveable(initialAddress) { mutableStateOf<String?>(null) }
    var countryError by rememberSaveable(initialAddress) { mutableStateOf<String?>(null) }
    val focusManager = LocalFocusManager.current

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = if (initialAddress == null) "Nueva dirección" else "Editar dirección",
                style = androidx.compose.material3.MaterialTheme.typography.titleMedium
            )
            OutlinedTextField(
                value = street,
                onValueChange = { street = it; streetError = null },
                label = { Text("Calle") },
                isError = streetError != null,
                supportingText = streetError?.let { { Text(it) } },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = city,
                onValueChange = { city = it; cityError = null },
                label = { Text("Ciudad") },
                isError = cityError != null,
                supportingText = cityError?.let { { Text(it) } },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                keyboardActions = KeyboardActions(onNext = { focusManager.moveFocus(FocusDirection.Down) }),
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = country,
                onValueChange = { country = it; countryError = null },
                label = { Text("País") },
                isError = countryError != null,
                supportingText = countryError?.let { { Text(it) } },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
                keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    streetError = if (street.isBlank()) "La calle es requerida" else null
                    cityError = if (city.isBlank()) "La ciudad es requerida" else null
                    countryError = if (country.isBlank()) "El país es requerido" else null
                    if (streetError == null && cityError == null && countryError == null) {
                        onSave(
                            Address(
                                id = initialAddress?.id ?: 0L,
                                clientId = clientId,
                                street = street.trim(),
                                city = city.trim(),
                                country = country.trim()
                            )
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (initialAddress == null) "Guardar dirección" else "Actualizar dirección")
            }
        }
    }
}
