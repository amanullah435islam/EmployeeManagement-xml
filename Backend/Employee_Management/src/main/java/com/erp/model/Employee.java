package com.erp.model;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


	@Entity
	@Table(name = "employees")
	@XmlRootElement(name = "employee")
	public class Employee {

	    @Id
	    private int id;

	    private String firstname;
	    private String lastname;
	    private String title;
	    private String division;
	    private String building;
	    private String room;

	    
	    @XmlElement
	    public int getId() { return id; }
	    public void setId(int id) { this.id = id; }

	    @XmlElement
	    public String getFirstname() { return firstname; }
	    public void setFirstname(String firstname) { this.firstname = firstname; }

	    @XmlElement
	    public String getLastname() { return lastname; }
	    public void setLastname(String lastname) { this.lastname = lastname; }

	    @XmlElement
	    public String getTitle() { return title; }
	    public void setTitle(String title) { this.title = title; }

	    @XmlElement
	    public String getDivision() { return division; }
	    public void setDivision(String division) { this.division = division; }

	    @XmlElement
	    public String getBuilding() { return building; }
	    public void setBuilding(String building) { this.building = building; }

	    @XmlElement
	    public String getRoom() { return room; }
	    public void setRoom(String room) { this.room = room; }
	}
