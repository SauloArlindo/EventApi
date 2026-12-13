package com.eventostec.api.DTOs.addressDTOs;


public record AddressRequestDTO(
    String uf,
    String city,
    String eventId
) {}
