package com.eventostec.api.domain.cupon;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;

import com.eventostec.api.domain.event.Events;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "cupon")
@Entity
@Getter
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
public class Cupon {

    @Id
    @GeneratedValue
    private UUID id;
    
    private Float discount;

    @Column(unique = true)
    private String code;

    private Boolean valid;

    @Autowired
    private Events id_event;

}
