package com.erp.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.erp.loader.XMLDataLoader;
import com.erp.model.Employee2;
import com.erp.repository.Employee2Repository;

import java.util.List;


@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api/employees")
public class Employee2Controller {

    @Autowired
    private Employee2Repository repository;

    @Autowired
    private XMLDataLoader xmlDataLoader;   
    
 // 1. List all employees
    @GetMapping
    public List<Employee2> listEmployees() {
        return repository.findAll();
    }

    // 2. Search by Employee ID
    @GetMapping("/{id}")
    public Employee2 getEmployee(@PathVariable int id) {
        return repository.findById(id).orElse(null);
    }

    // 3. Search by Employee Name (first or last name)
    @GetMapping("/search")
    public List<Employee2> searchByName(@RequestParam String name) {
        return repository.findByFirstnameContainingIgnoreCaseOrLastnameContainingIgnoreCase(name, name);
    }

    // 4. Update Employee by ID
    @PutMapping("/{id}")
    public Employee2 updateEmployee(@PathVariable int id, @RequestBody Employee2 updated) {
        return repository.findById(id).map(emp -> {
            emp.setFirstname(updated.getFirstname());
            emp.setLastname(updated.getLastname());
            emp.setDivision(updated.getDivision());
            emp.setBuilding(updated.getBuilding());
            emp.setTitle(updated.getTitle());
            emp.setRoom(updated.getRoom());
            return repository.save(emp);
        }).orElse(null);
    }

    // 5. Update Employee by Name (first name ভিত্তিতে)
    @PutMapping("/updateByName")
    public List<Employee2> updateEmployeeByName(@RequestParam String name, @RequestBody Employee2 updated) {
        List<Employee2> employees = repository.findByFirstnameContainingIgnoreCaseOrLastnameContainingIgnoreCase(name, name);
        for (Employee2 emp : employees) {
            emp.setFirstname(updated.getFirstname());
            emp.setLastname(updated.getLastname());
            emp.setDivision(updated.getDivision());
            emp.setBuilding(updated.getBuilding());
            emp.setTitle(updated.getTitle());
            emp.setRoom(updated.getRoom());
            repository.save(emp);
        }
        return employees;
    }

    // 6. Delete Employee by ID
    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable int id) {
        repository.deleteById(id);
    }

    // 7. Import XML Data
    @PostMapping("/import")
    public String importXML() {
        xmlDataLoader.loadData();
        return "XML Data Imported Successfully!";
    }
    
}
