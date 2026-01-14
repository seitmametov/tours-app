package com.devbaktiyarov.tours_app.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data
@Entity
@Table(name = "guide_details")
public class GuideDetails {

    @Id
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    private Double averageRating;
    private Integer ratingCount;

    private LocalDate startedAt;        

    @Column(length = 2000)
    private String description;    
}
