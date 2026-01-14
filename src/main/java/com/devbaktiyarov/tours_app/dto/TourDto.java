package com.devbaktiyarov.tours_app.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import com.devbaktiyarov.tours_app.constant.Region;

import lombok.Data;


@Data
public class TourDto{
    private Long id;
    private String title;
    private String author;
    private BigDecimal price;
    private Short tourDuration;
    private Double rating;
    private Short placesLeft;
    private Region region;
    private String image;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Short getTourDuration() {
        return tourDuration;
    }

    public void setTourDuration(Short tourDuration) {
        this.tourDuration = tourDuration;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public Short getPlacesLeft() {
        return placesLeft;
    }

    public void setPlacesLeft(Short placesLeft) {
        this.placesLeft = placesLeft;
    }

    public Region getRegion() {
        return region;
    }

    public void setRegion(Region region) {
        this.region = region;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}


