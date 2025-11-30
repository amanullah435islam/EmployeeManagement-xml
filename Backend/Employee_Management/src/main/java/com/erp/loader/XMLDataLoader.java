package com.erp.loader;


import com.erp.model.Employee2;
import com.erp.model.Employees2Wrapper;
import com.erp.repository.Employee2Repository;
import com.fasterxml.jackson.dataformat.xml.XmlMapper;
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.stereotype.Component;

	import java.io.File;
	import java.util.List;

	@Component
	public class XMLDataLoader {

	    @Autowired
	    private Employee2Repository employeeRepository;

	    public void loadData() {
	        try {
	        	
	            XmlMapper xmlMapper = new XmlMapper();
	            Employees2Wrapper employees = xmlMapper.readValue(new File("employees.xml"), Employees2Wrapper.class);

	            List<Employee2> employeeList = employees.getEmployee();
	            employeeRepository.saveAll(employeeList);

	            System.out.println("Employees data saved successfully!");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}

