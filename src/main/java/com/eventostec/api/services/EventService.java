package com.eventostec.api.services;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.amazonaws.services.s3.AmazonS3;
import com.eventostec.api.DTOs.eventDTOs.EventRequestDTO;
import com.eventostec.api.domain.event.Events;

@Service
public class EventService {


    @Autowired
    private AmazonS3 s3Client;

    @Value("${aws.bucket.name}")
    private String bucketName;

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
        newEvent.setImage(data.image());

        return newEvent;
    }

    public String uploadImage(MultipartFile multipartFile){
        String imgname = UUID.randomUUID() + "-" + multipartFile.getOriginalFilename();

        try{
            File file = this.convertMultiparToFile(multipartFile);
            s3Client.putObject(bucketName,imgname,file);
            file.delete();
            return s3Client.getUrl(bucketName, imgname).toString();
        } catch(Exception e){
            System.out.println("Erro ao subir arquivo");
        }

        return "";
    }

    private File convertMultiparToFile(MultipartFile multipartFile) throws  IOException {
        File convertFile = new File(multipartFile.getOriginalFilename());
        FileOutputStream fos = new FileOutputStream(convertFile);
        fos.write(multipartFile.getBytes());
        fos.close();
        return convertFile;
    }

}
