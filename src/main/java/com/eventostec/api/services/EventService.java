package com.eventostec.api.services;

import java.util.Date;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.eventostec.api.DTOs.eventDTOs.EventRequestDTO;
import com.eventostec.api.domain.event.Events;

@Service
public class EventService {

    public Events creatEvent(EventRequestDTO data){
        String img_url = null;
        if(data.image() != null){
            img_url = this.uploadImage(data.image());
        }
        Events newEvent = new Events();
        newEvent.setTitle(data.title());
        newEvent.setDescription(data.description());
        newEvent.setDate_event(new Date(data.date_event()));
        newEvent.setRemote(data.remote());
        newEvent.setEvent_url(data.event_url());
        newEvent.setImg_url(img_url);

        return newEvent;
    }

    public String uploadImage(MultipartFile multipartFile){
        return "";
    }

}
