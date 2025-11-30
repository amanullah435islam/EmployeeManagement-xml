package com.erp.service;

//@Service
//public class EmployeeService {
//
//    @Autowired
//    private EmployeeRepository employeeRepository;
//
//    public void importEmployeesFromXML(String xmlPath) {
//        try {
//            File file = new File(xmlPath);
//            JAXBContext jaxbContext = JAXBContext.newInstance(EmployeesWrapper.class);
//            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
//
//            EmployeesWrapper employeesWrapper = (EmployeesWrapper) unmarshaller.unmarshal(file);
//            List<Employee> employees = employeesWrapper.getEmployees();
//
//            employeeRepository.saveAll(employees);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    public List<Employee> getAllEmployees() {
//        return employeeRepository.findAll();
//    }
//}

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.erp.model.Employee;
import com.erp.model.EmployeesWrapper;
import com.erp.repository.EmployeeRepository;
import java.io.File;
import java.util.List;
import java.util.Optional;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Unmarshaller;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public void importEmployeesFromXML(String xmlPath) {
        try {
            File file = new File(xmlPath);
            JAXBContext jaxbContext = JAXBContext.newInstance(EmployeesWrapper.class);
            Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
            EmployeesWrapper wrapper = (EmployeesWrapper) unmarshaller.unmarshal(file);

            List<Employee> employees = wrapper.getEmployees();
            employeeRepository.saveAll(employees);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
  
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Optional<Employee> getEmployeeById(int id) {
        return employeeRepository.findById(id);
    }
 
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public boolean deleteEmployee(int id) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}

