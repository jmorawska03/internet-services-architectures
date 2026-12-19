import { Component, OnInit } from '@angular/core';
import { RouterModule, ActivatedRoute } from '@angular/router';
import { EmployeeService } from '../../services/employee';
import { DepartmentService } from '../../services/department';
import { ChangeDetectorRef } from '@angular/core';
import { Employee } from '../../models/employee';
import { Department } from '../../models/department';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-department-details',
  imports: [RouterModule, CommonModule],
  templateUrl: './department-details.html',
  styleUrl: './department-details.css',
})
export class DepartmentDetailsComponent implements OnInit{
  department:Department | undefined
  employees:Employee[] = []
  constructor(private employeeService: EmployeeService, private departmentService: DepartmentService, private route: ActivatedRoute, private cdr: ChangeDetectorRef){};

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if(id){
      this.departmentService.getDepartment(id).subscribe({
        next:(data) => {
          this.department = data;
          this.cdr.detectChanges();
        },
        error: (err) => {
        console.error("Error fetching department data: ", err);
      }
      })
      this.loadEmployees(id);
    }
  }

  loadEmployees(id: string): void {
    this.employeeService.getEmployeesByDepartments(id).subscribe({
      next:(data) => {
        this.employees = data;
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error("Error fetching employees data: ", err);
      }
    })
  }

  deleteEmployees(id: string): void {
    this.employeeService.deleteEmployee(id).subscribe({
      next:() => {
        if (this.department){
          this.loadEmployees(this.department.id);
        }
      },
      error: (err) => {
        console.error("Error deleting employees data: ", err);
      }
    })
  }

}
