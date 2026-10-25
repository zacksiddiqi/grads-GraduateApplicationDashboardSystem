package com.capstoneProject.grads.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "Requirement")
public class Requirement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn (name = "application_id")
    private Application application;

    @Column(name = "req_type", nullable = false, length = 100)
    private String reqType;

    private boolean completed;

    @Column(name = "completed_on")
    private LocalDateTime completedOn;

    public Requirement(Application application, String reqType){
        this.application = application;
        this.reqType = reqType;
    }
}
