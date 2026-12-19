import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute, RouterModule, Router } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { DepartmentService } from '../../services/department';
import { Department } from '../../models/department';

@Component({
  selector: 'app-department-form',
  imports: [CommonModule, RouterModule, FormsModule],
  templateUrl: './department-form.html',
  styleUrl: './department-form.css',
})
export class DepartmentFormComponent implements OnInit{
  department: Partial<Department> = {
    name: '',
    floor: 0
  };

  isEditMode = false;
  departmentId: string | null = null;

  constructor(private departmentService: DepartmentService, private router: Router, private route: ActivatedRoute, private cdr: ChangeDetectorRef){};

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');

    if(id) {
      this.isEditMode = true;
      this.departmentId = id;
      this.loadDepartments(this.departmentId);
    }

  };

  loadDepartments(id: string):void {
    this.departmentService.getDepartment(id).subscribe({
      next:(data) => {
        this.department = data;
        console.log("Departments fetched");
        this.cdr.detectChanges();
      },
      error: (err) => {
        console.error("Error fetching department data: ", err);
      }
    })
  }

  onSubmit(): void{
    if(this.isEditMode && this.departmentId) {
      this.departmentService.updateDepartment(this.departmentId, this.department).subscribe({
        next:() => {
          this.router.navigate(["/departments"]);
        },
        error:(err) => {
        console.error("Updating error: ", err);
        alert("Failed to update the department.");
      }
      })
    }
    else{
    this.departmentService.createDepartment(this.department).subscribe({
      next:() => {
        this.router.navigate(["/departments"]);
      },
      error:(err) => {
        console.error("Saving error: ", err);
        alert("Failed to save the department.");
      }
    })
  }
  };


}

