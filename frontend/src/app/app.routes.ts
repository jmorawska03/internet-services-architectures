import { Routes } from '@angular/router';
import {DepartmentListComponent} from './components/department-list/department-list.component';
import { DepartmentFormComponent } from './components/department-form/department-form.component';
import { DepartmentDetailsComponent } from './components/department-details/department-details.component';
import { EmployeeFormComponent } from './components/employee-form/employee-form.component';
import { EmployeeDetailsComponent } from './components/employee-details/employee-details.component';

export const routes: Routes = [
    {path: 'departments', component: DepartmentListComponent},
    {path: 'departments/new', component: DepartmentFormComponent},
    {path: 'departments/:id/edit', component: DepartmentFormComponent},
    {path: 'departments/:id', component: DepartmentDetailsComponent},
    {path: 'departments/:departmentId/employees/new', component: EmployeeFormComponent},
    {path: 'departments/:departmentId/employees/:employeeId/edit', component: EmployeeFormComponent},
    {path: 'departments/:departmentId/employees/:employeeId', component: EmployeeDetailsComponent}
];
