package com.thinkworks.payrollsystem.runner;

import com.thinkworks.payrollsystem.dto.Department;
import com.thinkworks.payrollsystem.dto.Employee;
import com.thinkworks.payrollsystem.enums.DepartmentType;
import com.thinkworks.payrollsystem.enums.Designation;
import com.thinkworks.payrollsystem.service.PayrollService;

public class MainRunner {
    public static void main(String[] args) {

        Employee employee1=new Employee(343,"Nicolus", Designation.INTERN,4532.67D,3743D);
        Employee employee2=new Employee(435,"Elsa",Designation.JUNIOR_DEVELOPER,7343D,4863);
        Employee employee3=new Employee(643,"Dustin",Designation.SENIOR_DEVELOPER,9846.83D,5674D);
        Employee employee4=new Employee(9343,"Lusy",Designation.DIRECTOR,10734.76D,6372D);
        Employee employee5=new Employee(56523,"Megan",Designation.INTERN,128645D,7626D);

        Employee[] employees={employee1,employee2,employee3,employee4,employee5};

        Department department1=new Department(8796,"Sales", DepartmentType.COMMERCIAL,employees);
        Department department2=new Department(6523,"Development",DepartmentType.TECHNICAL,employees);
        Department department3=new Department(6745,"Finance",DepartmentType.FINANCIAL,employees);
        Department department4=new Department(6458,"HR",DepartmentType.ADMINISTRATIVE,employees);
        Department department5=new Department(8642,"Operations",DepartmentType.OPERATIONAL,employees);

        Department[] departments={department1,department2,department3,department4,department5};

        PayrollService payrollService=new PayrollService();

        for (Employee employee:employees){
            payrollService.printEmployeeDetails(employee);
            System.out.println("   ");
        }

        for(Department department:departments) {
            payrollService.printDepartmentDetails(department);
            System.out.println("   ");
        }

        payrollService.calculateTotalCompanySalary(departments);
        System.out.println("   ");

        payrollService.findHighSalaryEmployees(employees);
        System.out.println("   ");


    }

}
