package com.alpha.theaterService.dto;

import java.sql.Date;
import java.time.LocalTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class NewShowDto {
    @Positive(message = "Movie ID must be greater than zero")
    private long movieId;
    @NotBlank(message = "Movie title cannot be empty")
    @Size(min = 1, max = 30, message = "Movie title must be between 1 and 30 characters")
    private String title;
    @NotBlank(message = "Description cannot be empty")
    private String description;
    @Positive(message = "Duration must be greater than zero")
    private double duration;
    @NotBlank(message = "Language cannot be empty")
    private String language;
    @Positive(message = "Screen number must be greater than zero")
    private int screennumber;
    @NotNull(message = "Show date is required")
    private Date date;
    @NotNull(message = "Show time is required")
    private LocalTime time;
    @NotNull(message = "Ticket price is required")
    @Positive(message = "Ticket price must be greater than zero")
    private Double price;
    @Positive(message = "Capacity must be greater than zero")
    private int capacity;

    public long getMovieId() {
        return movieId;
    }

    public void setMovieId(long movieId) {
        this.movieId = movieId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public int getScreennumber() {
        return screennumber;
    }

    public void setScreennumber(int screennumber) {
        this.screennumber = screennumber;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }
    
    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}