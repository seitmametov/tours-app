package com.devbaktiyarov.tours_app.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tour_photo")
public class TourPhoto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "photo_url", length = 1000)
    private String photoUrl;

    @ManyToOne
    @JoinColumn(name = "tour_id")
    private Tour tour;

    public String getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(String photoUrl) {
        this.photoUrl = photoUrl;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Tour getTour() {
        return tour;
    }

    public void setTour(Tour tour) {
        this.tour = tour;
    }
}

