package com.eventostec.api.DTOs.couponDTOs;

import java.util.Date;
import java.util.UUID;

import com.eventostec.api.DTOs.eventDTOs.EventResponseDTO;

public record CouponResponseDTO(
    UUID id,
    String code,
    Integer discount,
    Date valid,
    EventResponseDTO event   
) {

}
