package com.alpha.theaterService.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class UpdateTheaterDto {

    @Size(min = 2, max = 100, message = "Theater name must be between 2 and 100 characters")
    private String name;
    private String description;
    private String city;
    @Min(value = 1000000000L,message = "contact number must be of 10 digits")
    @Max(value = 9999999999L,message = "contact number must be of 10 digits")
    private Long contactno;
    @Email(message = "Enter a valid email address")
    private String mailid;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public Long getContactno() {
		return contactno;
	}
	public void setContactno(Long contactno) {
		this.contactno = contactno;
	}
	public String getMailid() {
		return mailid;
	}
	public void setMailid(String mailid) {
		this.mailid = mailid;
	}

    
}