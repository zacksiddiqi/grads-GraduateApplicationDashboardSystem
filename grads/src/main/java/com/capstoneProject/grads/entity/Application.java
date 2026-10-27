package com.capstoneProject.grads.entity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="Application")

public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "university_id", nullable = false)
    private University university;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ApplicationStatus status = ApplicationStatus.not_started;

    private LocalDate deadline;

    @Column(name = "submitted_date")
    private LocalDate submittedDate;

    @Column(name = "opening_date")
    private LocalDate openingDate;

    @Enumerated(EnumType.STRING)
    private RouteType route;

    @Column(precision = 5, scale = 2)
    private BigDecimal fee;

    @Column(columnDefinition = "text")
    private String notes;

    @JsonIgnore
    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("id ASC")
    private List<Requirement> requirementsList = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("id ASC")
    private List<Recommender> recommendersList = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "application", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("id ASC")
    private List<Documents> documentsList = new ArrayList<>();

    //helper methods for the template files
    @JsonIgnore
    public Long getDaysLeft(){
        return deadline == null ? null : ChronoUnit.DAYS.between(LocalDate.now(), deadline);
    }

    @JsonIgnore
    public int getRequirementsCount(){
        return requirementsList.size();
    }

    @JsonIgnore
    public long getCompletedRequirementsCount(){
        return requirementsList.stream().filter(Requirement::isCompleted).count();
    }

    @JsonIgnore
    public int getRequirementsPercent(){
        return requirementsList.isEmpty() ? 0 : (int) (getCompletedRequirementsCount() * 100 / requirementsList.size());
    }

    @JsonIgnore
    public String getCode(){
        return String.format("APP-%04d",id);
    }

    // is an application period open yet?
    @JsonIgnore
    public boolean isOpen(){
        return status == ApplicationStatus.not_started || status == ApplicationStatus.in_progress;
    }

    @JsonIgnore
    public String getDueText(){
        Long d = getDaysLeft();
        if (d == null) return "No Deadline";
        if (!isOpen() && d < 0) return "Closed";
        if (d == 0) return "Due today";
        if (d == 1) return "Due tommorow";
        if (d > 0) return "In " + d + " days";
        return Math.abs(d) + " days ago";
    }

    @JsonIgnore
    public String getDueTone(){
        Long d = getDaysLeft();
        if (d == null || !isOpen()) return "t-neutral";
        if (d <= 7) return "t-critical";
        if (d <= 21) return "t-warn";
        return "t-neutral";
    }

    @JsonIgnore
    public long getReceivedRecommenderCount(){
        return recommendersList.stream()
                .filter(r -> r.getLetterStatus() == LetterStatus.received)
                .count();
    }

}
