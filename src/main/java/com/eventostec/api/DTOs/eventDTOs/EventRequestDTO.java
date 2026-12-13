package com.eventostec.api.DTOs.eventDTOs;

import java.util.Date;

public record EventRequestDTO(
    String title,
    String description,
    Date date_event,
    Boolean remote,
    String img_url,
    String event_url
) {

}
