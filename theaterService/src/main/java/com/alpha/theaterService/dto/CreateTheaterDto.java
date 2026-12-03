package com.alpha.theaterService.dto;

import com.alpha.theaterService.entity.Address;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class CreateTheaterDto {
	@NotBlank(message = "Theater name is required")
    @Size(min = 2, max = 100, message = "Theater name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Description is required")
    private String description;

    @NotBlank(message = "City is required")
    private String city;

    @NotNull(message = "Contact number is required")
    @Min(value = 1000000000L,message = "phone number must be of 10 digits")
    @Max(value = 9999999999L,message = "phone number must be of 10 digits")
    private Long contactnumber;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    private String mailid;

    @Positive(message = "Total screens must be greater than zero")
    private int totalscreens;

    @NotNull(message = "Address is required")
    private Address address;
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
	public Long getContactnumber() {
		return contactnumber;
	}
	public void setContactnumber(Long contactnumber) {
		this.contactnumber = contactnumber;
	}
	public String getMailid() {
		return mailid;
	}
	public void setMailid(String mailid) {
		this.mailid = mailid;
	}
	public int getTotalscreens() {
		return totalscreens;
	}
	public void setTotalscreens(int totalscreens) {
		this.totalscreens = totalscreens;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
    
}
