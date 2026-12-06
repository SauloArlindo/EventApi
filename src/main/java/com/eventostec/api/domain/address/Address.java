package com.eventostec.api.domain.address;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;

import com.eventostec.api.domain.event.Events;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "address")
@Entity
@Getter
@Setter 
@AllArgsConstructor
@NoArgsConstructor 
public class Address {

    @Id
    @GeneratedValue
    private UUID id;
    private String uf;
    private String city;

    @Autowired
    private Events  id_event;


}
