package com.alpha.theaterService.dto;

import java.sql.Date;
import java.time.LocalTime;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class UpdateShowDto {
    @NotNull(message = "Show date is required")
    private Date date;
    @NotNull(message = "Show time is required")
    private LocalTime time;
    @Positive(message = "Screen number must be greater than zero")
    private int screennumber;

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

    public int getScreennumber() {
        return screennumber;
    }

    public void setScreennumber(int screennumber) {
        this.screennumber = screennumber;
    }
}