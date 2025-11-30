import { Component, OnInit } from '@angular/core';
import { Employee, EmployeeService } from 'src/app/service/employee.service';


@Component({
  selector: 'app-employee',
  templateUrl: './employee.component.html',
  styleUrls: ['./employee.component.css']
})
export class EmployeeComponent implements OnInit {
  employees: Employee[] = [];
  selectedEmployee: Employee | null = null;
  searchId: number | null = null;
  searchName: string = '';
  message: string = '';

  constructor(private employeeService: EmployeeService) {}

  ngOnInit(): void {
    this.loadEmployees();
  }

  // Load all employees
  loadEmployees(): void {
    this.employeeService.getEmployees().subscribe(data => {
      this.employees = data;
    });
  }

  // Search by ID
  searchById(): void {
    if (this.searchId) {
      this.employeeService.getEmployeeById(this.searchId).subscribe(emp => {
        this.employees = emp ? [emp] : [];
      });
    }
  }

  // Search by name
  searchByName(): void {
    if (this.searchName.trim() !== '') {
      this.employeeService.searchEmployees(this.searchName).subscribe(data => {
        this.employees = data;
      });
    }
  }

  // Select employee for editing
  editEmployee(emp: Employee): void {
    this.selectedEmployee = { ...emp };
  }

  // Update employee
  updateEmployee(): void {
    if (this.selectedEmployee) {
      this.employeeService.updateEmployee(this.selectedEmployee.id, this.selectedEmployee)
        .subscribe(() => {
          this.message = 'Employee updated successfully!';
          this.loadEmployees();
          this.selectedEmployee = null;
        });
    }
  }

  // Delete employee
  deleteEmployee(id: number): void {
    this.employeeService.deleteEmployee(id).subscribe(() => {
      this.message = 'Employee deleted successfully!';
      this.loadEmployees();
    });
  }

  // Import XML Data
  importXML(): void {
    this.employeeService.importXML().subscribe(msg => {
      this.message = msg;
      this.loadEmployees();
    });
  }
}
