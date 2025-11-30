import { Component, OnInit } from '@angular/core';
import { Employee } from 'src/app/model/employee';
import { EmployeeService } from 'src/app/service/employee.service';


@Component({
  selector: 'app-employee-list',
  template: `
    <h2>Employee List</h2>
    <button (click)="importXML()">Import XML</button>
    <table border="1" *ngIf="employees.length > 0">
      <tr>
        <th>ID</th><th>First</th><th>Last</th><th>Title</th><th>Division</th><th>Building</th><th>Room</th><th>Actions</th>
      </tr>
      <tr *ngFor="let emp of employees">
        <td>{{emp.id}}</td>
        <td>{{emp.firstname}}</td>
        <td>{{emp.lastname}}</td>
        <td>{{emp.title}}</td>
        <td>{{emp.division}}</td>
        <td>{{emp.building}}</td>
        <td>{{emp.room}}</td>
        <td>
          <button (click)="deleteEmployee(emp.id!)">Delete</button>
        </td>
      </tr>
    </table>
  `
})
export class EmployeeListComponent implements OnInit {
  employees: Employee[] = [];

  constructor(private employeeService: EmployeeService) {}

  ngOnInit(): void {
    this.loadEmployees();
  }

  loadEmployees() {
    this.employeeService.listEmployees().subscribe(data => this.employees = data);
  }

  deleteEmployee(id: number) {
    this.employeeService.deleteEmployee(id).subscribe(() => this.loadEmployees());
  }

  importXML() {
    this.employeeService.importXML().subscribe(() => this.loadEmployees());
  }
}














// import { Component, OnInit } from '@angular/core';
// import { Employee } from 'src/app/model/employee';
// import { EmployeeService } from 'src/app/service/employee.service';


// @Component({
//   selector: 'app-employee-list',
//   templateUrl: './employee-list.component.html',
//   styleUrls: ['./employee-list.component.css']
// })
// export class EmployeeListComponent implements OnInit {
//   employees: Employee[] = [];
//   searchId: number | null = null;
//   //selectedEmployee: Employee | null = null;
//   constructor(private empService: EmployeeService) {}

//   ngOnInit(): void {
//     this.loadEmployees();
//   }

//   selectedEmployee: Employee = { 
//   id: 0, 
//   firstname: '', 
//   lastname: '', 
//   title: '', 
//   division: '', 
//   building: '', 
//   room: '' 
// };

//   loadEmployees() {
//     this.empService.getEmployees().subscribe(data => {
//       this.employees = data;
//     });
//   }

//   searchEmployee() {
//     if (this.searchId) {
//       this.empService.getEmployeeById(this.searchId).subscribe(emp => {
//         this.selectedEmployee = emp;
//         this.employees = [emp];
//       });
//     } else {
//       this.loadEmployees();
//     }
//   }
  
//     editEmployee(emp: Employee) {
//     this.selectedEmployee = { ...emp };  // Copy employee to avoid two-way binding issues
//   }

//   deleteEmployee(id: number) {
//     this.empService.deleteEmployee(id).subscribe(() => {
//       this.loadEmployees();
//     });
//   }

//   importEmployees() {
//     this.empService.importEmployees().subscribe(() => {
//       alert('Employees imported successfully!');
//       this.loadEmployees();
//     });
//   }
// }
