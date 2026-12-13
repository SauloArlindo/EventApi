package com.eventostec.api.DTOs.couponDTOs;

import java.util.Date;

public record CouponUpdateDTO(
    String code,
    Integer disccount,
    Date valid
) {

}
