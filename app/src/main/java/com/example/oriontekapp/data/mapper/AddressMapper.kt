package com.example.oriontekapp.data.mapper

import com.example.oriontekapp.data.local.entity.AddressEntity
import com.example.oriontekapp.domain.model.Address

fun AddressEntity.toDomain(): Address = Address(
    id = id,
    clientId = clientId,
    street = street,
    city = city,
    country = country
)

fun Address.toEntity(): AddressEntity = AddressEntity(
    id = id,
    clientId = clientId,
    street = street,
    city = city,
    country = country
)
