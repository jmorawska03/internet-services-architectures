import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { DepartmentService } from '../../services/department';
import { Department } from '../../models/department';

@Component({
  selector: 'app-department-list',
  imports: [RouterModule, CommonModule],
  templateUrl: './department-list.html',
  styleUrl: './department-list.css',
})
export class DepartmentListComponent implements OnInit{
  departments: Department[] = []
  constructor(private departmentService: DepartmentService, private cdr: ChangeDetectorRef) {};

  ngOnInit(): void {
    this.loadDepartments();
  }

  loadDepartments():void {
    this.departmentService.getDepartments().subscribe ({
      next: (data) => {
        this.departments = data;
        console.log("Departments fetched");
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error("Error fetching department data: ", err);
      }
    })
  }

  deleteDepartments(id: string):void {
    this.departmentService.deleteDepartment(id).subscribe ({
      next: () => {
        this.loadDepartments();
        this.cdr.detectChanges();
      },
       error: (err) => {
        console.error("Error deleting department data: ", err);
      }
    })

  }


}



