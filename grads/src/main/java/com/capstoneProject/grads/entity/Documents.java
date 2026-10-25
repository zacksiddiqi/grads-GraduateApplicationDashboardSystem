package com.capstoneProject.grads.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.net.Inet4Address;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "Document")
public class Documents {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "application_id", nullable = false)
    private Application application;

    @Column(name = "doc_type", nullable = false, length = 100)
    private String docType;

    @Column(length = 50)
    private String version;

    @Column(name = "file_path", length = 200)
    private String file_path;

    public Documents(Application application, String docType, String version, String file_path){
        this.application = application;
        this.docType = docType;
        this.version = version;
        this.file_path = file_path;
    }
}
