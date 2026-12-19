import { CommonModule } from '@angular/common';
import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { RouterModule, ActivatedRoute, Route, Router } from '@angular/router';
import { EmployeeService } from '../../services/employee';
import { Employee } from '../../models/employee';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-employee-form',
  imports: [RouterModule, CommonModule, FormsModule],
  templateUrl: './employee-form.html',
  styleUrl: './employee-form.css',
})
export class EmployeeFormComponent implements OnInit{
  employee: Partial<Employee> = {
    name: '',
    surname: '',
    salary: 0
  };

  departmentId: string | null = null;
  employeeId: string | null = null;
  isEditMode = false;

  constructor(private employeeService: EmployeeService, private router: Router, private route: ActivatedRoute, private cdr: ChangeDetectorRef){}

  ngOnInit(): void {
    const idDep = this.route.snapshot.paramMap.get('departmentId');
    const idEmp = this.route.snapshot.paramMap.get('employeeId');

    if(idDep && idEmp) {
      this.departmentId = idDep;
      this.employeeId = idEmp;
      this.isEditMode = true;
      this.loadEmployees();
    }
  };

  loadEmployees(): void{
    if(this.employeeId) {
      this.employeeService.getEmployee(this.employeeId).subscribe({
        next:(data) => {
          this.employee = data;
          this.cdr.detectChanges();
        },
        error: (err) => {
        console.error("Error fetching employee data: ", err);
      }
      })
    }
  }

  onSubmit(): void{
    if(this.isEditMode && this.departmentId && this.employeeId) {
      this.employeeService.updateEmployee(this.departmentId, this.employeeId, this.employee).subscribe({
        next:() => {
          this.goBack();
        },
        error:(err) => {
        console.error("Updating error: ", err);
        alert("Failed to update the department.");
      } 
      })
    }
    else if(this.departmentId) {
      this.employeeService.createEmployee(this.departmentId, this.employee).subscribe({
      next:() => {
        this.goBack();
        this.cdr.detectChanges();
      },
      error:(err) => {
        console.error("Saving error: ", err);
        alert("Failed to save the employee.");
      } 
      })
    }
  }

  goBack(): void {
    if (this.departmentId) {
      this.router.navigate(["/departments", this.departmentId]);
    }
    else {
      this.router.navigate(["/departments"]);
    }
  }
}
