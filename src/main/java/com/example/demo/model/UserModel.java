package com.example.demo.model;

import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class UserModel {

	@Id
	@GeneratedValue
	
	private UUID userId;
	private String name;
	private String email;
	private String contact;
	public UserModel() {
		super();
	}
	public UserModel(UUID userId, String name, String email, String contact) {
		super();
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.contact = contact;
	}
	public UUID getUserId() {
		return userId;
	}
	public void setUserId(UUID userId) {
		this.userId = userId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	
}
