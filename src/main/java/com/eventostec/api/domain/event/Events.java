package com.eventostec.api.domain.event;

import java.util.Date;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "events")
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor 
public class Events {

    @Id
    @GeneratedValue
    private UUID id;
    private String title;
    private String description;
    private Boolean remote;
    private String img_url;
    private String event_url;
    private Date date_event;    


}
