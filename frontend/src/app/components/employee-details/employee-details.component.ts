import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { EmployeeService } from '../../services/employee';
import { ActivatedRoute, RouterModule } from '@angular/router';
import { Employee } from '../../models/employee';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-employee-details',
  imports: [CommonModule, RouterModule],
  templateUrl: './employee-details.html',
  styleUrl: './employee-details.css',
})
export class EmployeeDetailsComponent implements OnInit{
  employee: Employee | undefined;
  id: string | null = null;

  constructor( private employeeService: EmployeeService, private route: ActivatedRoute, private cdr: ChangeDetectorRef){};

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('employeeId');
    this.id = id;
    this.loadEmployee();
  }

  loadEmployee(): void {
    if (this.id) {
      this.employeeService.getEmployee(this.id).subscribe({
        next:(data) => {
          this.employee = data;
          this.cdr.detectChanges();
        },
        error: (err) => {
        console.error("Error fetching employees data: ", err);
      }
      })
    }
  }
}
