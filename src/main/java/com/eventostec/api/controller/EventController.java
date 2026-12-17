package com.eventostec.api.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.eventostec.api.DTOs.eventDTOs.EventRequestDTO;
import com.eventostec.api.domain.event.Events;
import com.eventostec.api.services.EventService;

@RestController
@RequestMapping("api/events")
public class EventController {

    @Autowired
    private EventService eventService;


    @PostMapping(consumes="multipart/form-data")
    public ResponseEntity<Events> creatEvent(
        @RequestParam("title") String title,
        @RequestParam(value = "description" ,required= false) String description,
        @RequestParam("date_event") Long date_event,
        @RequestParam("remote") Boolean remote,
        @RequestParam("event_url") String event_url,
        @RequestParam(value = "image" , required= false) MultipartFile image
        ){
        EventRequestDTO eventRequestDTO = new EventRequestDTO(title,description,date_event,remote,event_url,image);
        Events eventcad = this.eventService.creatEvent(eventRequestDTO);
        
        return ResponseEntity.ok(eventcad);

    }


}
