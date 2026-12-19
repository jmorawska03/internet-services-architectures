export interface Employee {
    id: string,
    name: string,
    surname: string,
    salary: number,
    simplifiedDepartment?: {
        id: string,
        name: string,
    }
}
