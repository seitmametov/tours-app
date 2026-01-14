package com.devbaktiyarov.tours_app.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tour_departure_dates")
public class TourDepartureDate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime departureDateTime;

    @JsonBackReference
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tour_id", nullable = false)
    private Tour tour;

    private Integer placesLeft;


    @Override
    public String toString() {
        return "TourDepartureDate{" +
            "id=" + id +
            ", departureDateTime=" + departureDateTime +
            ", tourId=" + (tour != null ? tour.getId() : null) +
            '}';
    }

}
