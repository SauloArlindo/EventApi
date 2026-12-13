package com.eventostec.api.DTOs.eventDTOs;

import org.springframework.web.multipart.MultipartFile;

public record EventRequestDTO(
    String title,
    String description,
    Long date_event,
    Boolean remote,
    MultipartFile image,
    String event_url
) {

}
