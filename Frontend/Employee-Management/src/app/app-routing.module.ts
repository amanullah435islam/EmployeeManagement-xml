import {Routes} from '@angular/router';
import { EmployeeListComponent } from './controller/employee-list/employee-list.component';
import { EmployeeComponent } from './controller/employee/employee.component';
import { EmployeeFormComponent } from './controller/employee-form/employee-form.component';


const routes: Routes = [
  { path: '', redirectTo: '/emp', pathMatch: 'full' },
  { path: '**', redirectTo: '/emp' },
  
  { path: 'empList', component: EmployeeListComponent },
  { path: 'emp', component: EmployeeComponent },
  { path: 'empForm', component: EmployeeFormComponent },
];

export default routes;
