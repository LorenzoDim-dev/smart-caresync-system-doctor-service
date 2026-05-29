package com.smart_caresync_system.doctor_service.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "doctor")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long doctorId;

    private String name;

    private String surname;

    private String ssn;

    private String email;

    private String specialization;

    private String city;

    private String address;

}
