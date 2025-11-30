package com.erp.model;

	import jakarta.persistence.Entity;
	import jakarta.persistence.Id;
import jakarta.persistence.Table;

	@Entity
	@Table(name = "employees")
	public class Employee2 {

	    @Id
	    private int id;

	    private String firstname;
	    private String lastname;
	    private String title;
	    private String division;
	    private String building;
	    private String room;
	    
	    
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getFirstname() {
			return firstname;
		}
		public void setFirstname(String firstname) {
			this.firstname = firstname;
		}
		public String getLastname() {
			return lastname;
		}
		public void setLastname(String lastname) {
			this.lastname = lastname;
		}
		public String getTitle() {
			return title;
		}
		public void setTitle(String title) {
			this.title = title;
		}
		public String getDivision() {
			return division;
		}
		public void setDivision(String division) {
			this.division = division;
		}
		public String getBuilding() {
			return building;
		}
		public void setBuilding(String building) {
			this.building = building;
		}
		public String getRoom() {
			return room;
		}
		public void setRoom(String room) {
			this.room = room;
		}

	    
	}

