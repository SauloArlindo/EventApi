package com.eventostec.api.DTOs.couponDTOs;

import java.util.Date;

public record CouponRequestDTO(
    String code,
    Integer discount,
    Date valid,
    String eventId
) {

}
