import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface Employee {
  id: number;
  firstname: string;
  lastname: string;
  title: string;
  division: string;
  building: string;
  room: string;
}

@Injectable({
  providedIn: 'root'
})
export class EmployeeService {
  private apiUrl = 'http://localhost:8080/api/employees';

  constructor(private http: HttpClient) {}

  listEmployees(): Observable<Employee[]> {
    return this.http.get<Employee[]>(this.apiUrl);
  }

  getEmployee(id: number): Observable<Employee> {
    return this.http.get<Employee>(`${this.apiUrl}/${id}`);
  }

  // Get all employees
  getEmployees(): Observable<Employee[]> {
    return this.http.get<Employee[]>(this.apiUrl);
  }

  // Get employee by ID
  getEmployeeById(id: number): Observable<Employee> {
    return this.http.get<Employee>(`${this.apiUrl}/${id}`);
  }

  // Search employees by name
  searchEmployees(name: string): Observable<Employee[]> {
    return this.http.get<Employee[]>(`${this.apiUrl}/search?name=${name}`);
  }

  // Update employee by ID
  updateEmployee(id: number, employee: Employee): Observable<Employee> {
    return this.http.put<Employee>(`${this.apiUrl}/${id}`, employee);
  }

  // Delete employee by ID
  deleteEmployee(id: number): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }

  // Import XML data
  importXML(): Observable<any> {
    return this.http.post(`${this.apiUrl}/import`, {}, { responseType: 'text' });
  }

}













// import { Injectable } from '@angular/core';
// import { HttpClient } from '@angular/common/http';
// import { Observable } from 'rxjs';
// import { Employee } from '../model/employee';


// @Injectable({
//   providedIn: 'root'
// })
// export class EmployeeService {
//   private baseUrl = 'http://localhost:8080/employees';  // তোমার Spring Boot এর URL

//   constructor(private http: HttpClient) {}

//   // 1️⃣ Import XML Employees
//   importEmployees(): Observable<any> {
//     return this.http.post(`${this.baseUrl}/import`, {});
//   }

//   // 2️⃣ Get all employees
//   getEmployees(): Observable<Employee[]> {
//     return this.http.get<Employee[]>(`${this.baseUrl}`);
//   }

//   // 3️⃣ Get employee by ID
//   getEmployeeById(id: number): Observable<Employee> {
//     return this.http.get<Employee>(`${this.baseUrl}/${id}`);
//   }

//   // 4️⃣ Create new employee
//   createEmployee(emp: Employee): Observable<Employee> {
//     return this.http.post<Employee>(`${this.baseUrl}`, emp);
//   }

//   // 5️⃣ Update employee
//   updateEmployee(id: number, emp: Employee): Observable<Employee> {
//     return this.http.put<Employee>(`${this.baseUrl}/${id}`, emp);
//   }

//   // 6️⃣ Delete employee
//   deleteEmployee(id: number): Observable<any> {
//     return this.http.delete(`${this.baseUrl}/${id}`, { responseType: 'text' });
//   }
// }
