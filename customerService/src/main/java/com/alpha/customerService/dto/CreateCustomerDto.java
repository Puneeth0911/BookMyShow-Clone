package com.alpha.customerService.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class CreateCustomerDto {

    private String name;
    @Email(message = "@gmail.com is missing")
    private String mail;
    @Min(value = 1000000000L,message = "phone number must be of 10 digits")
    @Max(value = 9999999999L,message = "phone number must be of 10 digits")
    private long phone;
    @Min(value = 10,message = "age must be greater than 10")
    @Max(value = 70,message = "age must be less than 70")
    private int age;
    private String gender;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public long getPhone() {
        return phone;
    }

    public void setPhone(long phone) {
        this.phone = phone;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}