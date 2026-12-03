package com.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "myaddress")
public class Address {
	@Id
	private int aid;
	private String city;
	private String state;
	private String country;

	@OneToOne(mappedBy = "addr", fetch = FetchType.LAZY)
	private Student s;

	public Address() {
		super();
	}

	public Address(int aid, String city, String state, String country, Student s) {
		super();
		this.aid = aid;
		this.city = city;
		this.state = state;
		this.country = country;
		this.s = s;
	}

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public Student getS() {
		return s;
	}

	public void setS(Student s) {
		this.s = s;
	}

	@Override
	public String toString() {
		return "Address [aid=" + aid + ", city=" + city + ", state=" + state + ", country=" + country 
				+ "]";
	}

}
