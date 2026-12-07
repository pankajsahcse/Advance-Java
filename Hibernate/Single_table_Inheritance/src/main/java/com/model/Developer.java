package com.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;


@Entity
@DiscriminatorValue("Dev")
public class Developer extends Employee {

	private String technology;

	public Developer() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Developer(int id, String name,String technology) {
		super(id,name);
		this.technology = technology;
	}

	public String getTechnology() {
		return technology;
	}

	public void setTechnology(String technology) {
		this.technology = technology;
	}
	

	@Override
	public String toString() {
		return "Developer [technology=" + technology + "]";
	}

}
