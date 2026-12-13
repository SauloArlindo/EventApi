package com.eventostec.api.DTOs.eventDTOs;

import java.util.Date;
import java.util.UUID;

public record EventResponseDTO(
    UUID id,
    String title,
    String description,
    Date date_event,
    Boolean remote,
    String event_url,
    String img_url
) {}
