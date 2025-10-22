package com.ram12.SpringBootMVC.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Alien {
	
	@Id
	private int AId;
	private String AName;
	private String ATech;
	
	public Alien() {} // Default Constructor
	
	public Alien(int id, String name, String tech) {
		super();
		AId = id;
		this.AName = name;
		this.ATech = tech;
	}
	public int getId() {
		return AId;
	}
	public void setId(int id) {
		AId = id;
	}
	public String getName() {
		return AName;
	}
	public void setName(String name) {
		this.AName = name;
	}
	public String getTech() {
		return ATech;
	}
	public void setTech(String tech) {
		this.ATech = tech;
	}
	@Override
	public String toString() {
		return "Alien [Id=" + AId + ", name=" + AName + ", tech=" + ATech + "]";
	}
	
	
}
