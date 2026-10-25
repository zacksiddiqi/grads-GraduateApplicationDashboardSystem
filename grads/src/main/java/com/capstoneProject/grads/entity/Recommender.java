package com.capstoneProject.grads.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "Recommender")
public class Recommender {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id", nullable = false)
    private Application application;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(length = 150)
    private String email;

    @Column(length = 100)
    private String role;

    @Enumerated(EnumType.STRING)
    @Column(name = "letter_status")
    //assign default value
    private LetterStatus letterStatus = LetterStatus.not_requested;

    public Recommender(Application application, String name, String email, String role){
        this.application = application;
        this.name  = name;
        this.email = email;
        this.role = role;
    }

}
