package com.eventostec.api.DTOs.addressDTOs;

import java.util.UUID;

import com.eventostec.api.DTOs.eventDTOs.EventResponseDTO;

public record AddresResponseDTO(
    UUID id,
    String uf,
    String city,
    EventResponseDTO event
) {

}
