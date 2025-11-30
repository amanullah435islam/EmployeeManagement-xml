package com.erp.model;



	import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
	import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
	import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;
	import java.util.List;

	@JacksonXmlRootElement(localName = "employees")
	public class Employees2Wrapper {

	    @JacksonXmlElementWrapper(useWrapping = false)
	    @JacksonXmlProperty(localName = "employee")
	    private List<Employee2> employee;

	    public List<Employee2> getEmployee() {
	        return employee;
	    }

	    public void setEmployee(List<Employee2> employee) {
	        this.employee = employee;
	    }
	}
