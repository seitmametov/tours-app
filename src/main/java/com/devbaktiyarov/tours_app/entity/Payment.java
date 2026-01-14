package com.devbaktiyarov.tours_app.entity;

import java.time.LocalDateTime;

import org.springframework.data.annotation.CreatedDate;
import com.devbaktiyarov.tours_app.constant.PaymentStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;
    private Integer amount;
    
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private PaymentStatus status;
    
    @CreatedDate
    private LocalDateTime dateCreated; 
    
}
