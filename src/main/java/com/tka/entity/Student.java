package com.tka.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {
	@Id
	int stud_id;
	String name;
	String surname;
	String city;
	
	public Student(int stud_id, String name, String surname, String city) {
		super();
		this.stud_id = stud_id;
		this.name = name;
		this.surname = surname;
		this.city = city;
	}

	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getStud_id() {
		return stud_id;
	}

	public void setStud_id(int stud_id) {
		this.stud_id = stud_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSurname() {
		return surname;
	}

	public void setSurname(String surname) {
		this.surname = surname;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	@Override
	public String toString() {
		return "StudentEntities [stud_id=" + stud_id + ", name=" + name + ", surname=" + surname + ", city=" + city
				+ "]";
	}
	
	
	
	
	

}
