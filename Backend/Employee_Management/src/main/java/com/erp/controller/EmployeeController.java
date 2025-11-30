package com.erp.controller;


//@RestController
//@RequestMapping("/employees")
//public class EmployeeController {
//
//  @Autowired
//  private EmployeeService employeeService;
//
//  @PostMapping("/import")
//  public String importXML() {
//      employeeService.importEmployeesFromXML("src/main/resources/static/employees.xml");
//      return "Employees imported successfully!";
//  }
//
//  @GetMapping
//  public List<Employee> getAllEmployees() {
//      return employeeService.getAllEmployees();
//  }
//}
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.erp.model.Employee;
import com.erp.service.EmployeeService;
import java.util.List;
import java.util.Optional;



@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

 
    @PostMapping("/import")
    public String importXML() {
        employeeService.importEmployeesFromXML("src/main/resources/static/employees.xml");
        return "Employees imported successfully!";
    }

    // 2️⃣ Get all employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // 3️⃣ Get employee by ID
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable int id) {
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        if (employee.isPresent()) {
            return ResponseEntity.ok(employee.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 4️⃣ Create new employee
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.saveEmployee(employee);
    }

    // 5️⃣ Update employee
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable int id, @RequestBody Employee employeeDetails) {
        Optional<Employee> employee = employeeService.getEmployeeById(id);

        if (employee.isPresent()) {
            Employee e = employee.get();
            e.setFirstname(employeeDetails.getFirstname());
            e.setLastname(employeeDetails.getLastname());
            e.setTitle(employeeDetails.getTitle());
            e.setDivision(employeeDetails.getDivision());
            e.setBuilding(employeeDetails.getBuilding());
            e.setRoom(employeeDetails.getRoom());

            Employee updatedEmployee = employeeService.saveEmployee(e);
            return ResponseEntity.ok(updatedEmployee);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // 6️⃣ Delete employee
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable int id) {
        boolean deleted = employeeService.deleteEmployee(id);
        if (deleted) {
            return ResponseEntity.ok("Employee deleted successfully!");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}

