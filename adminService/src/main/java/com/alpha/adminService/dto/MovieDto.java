package com.alpha.adminService.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class MovieDto {
    @Positive(message = "Movie ID must be greater than zero")
    private long id;
    @NotBlank(message = "Movie title cannot be empty")
    @Size(max = 30, message = "Movie title cannot exceed 30 characters")
    private String title;
    @NotBlank(message = "Movie description cannot be empty")
    private String description;
    @NotBlank(message = "Movie cast cannot be empty")
    private String moviecast;
    @Positive(message = "Movie duration must be greater than zero")
    private double duration;
    @NotBlank(message = "Movie language cannot be empty")
    private String languages;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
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

    public String getMoviecast() {
        return moviecast;
    }

    public void setMoviecast(String moviecast) {
        this.moviecast = moviecast;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public String getLanguages() {
        return languages;
    }

    public void setLanguages(String languages) {
        this.languages = languages;
    }
}
