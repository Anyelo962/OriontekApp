package com.example.oriontekapp.data.mapper

import com.example.oriontekapp.data.local.entity.ClientEntity
import com.example.oriontekapp.data.local.entity.ClientWithAddresses
import com.example.oriontekapp.domain.model.Client

fun ClientWithAddresses.toDomain(): Client = Client(
    id = client.id,
    name = client.name,
    email = client.email,
    addresses = addresses.map { it.toDomain() }
)

fun Client.toEntity(): ClientEntity = ClientEntity(
    id = id,
    name = name,
    email = email
)
