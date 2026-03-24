package com.thinkworks.payrollsystem.service;

import com.thinkworks.payrollsystem.dto.Department;
import com.thinkworks.payrollsystem.dto.Employee;

public class PayrollService {
    public static final String COMPANY_NAME ="TechCorp Pvt Ltd";

    public void printEmployeeDetails(Employee employee){
        System.out.println("Employee Details");
        System.out.println("  ID : "+employee.getEmpId());
        System.out.println("  Name : "+employee.getName());
        System.out.println("  Designation Type : "+employee.getDesignation());
        System.out.println("  Salary : "+employee.getSalary());
        System.out.println("  Bonus : "+employee.getBonus());

    }

    public void printDepartmentDetails(Department department){
        System.out.println("Department Details");
        System.out.println("  ID : "+department.getDeptId());
        System.out.println("  Name : "+department.getDeptName());
        System.out.println("  Department Type : "+department.getDeptType());
        System.out.println("  Employee List");
        for(Employee employee:department.getEmployees()){
            System.out.println("    "+employee.getName());
        }
    }

    public double calculateTotalCompanySalary(Department[] departments){
        double totalCompanySalary=0;
        for(Department department:departments){
            totalCompanySalary+=department.calculateDepartmentSalary();
        }
        return totalCompanySalary;
    }

    public void findHighSalaryEmployees(Employee[] employees){
        for(Employee employee:employees){
            if(employee.getSalary()>=50000){
                System.out.println("Rich Employee : "+employee.getName());
            }
            else{
                System.out.println("Ask ur CEO to increase SALARY : "+employee.getName());
            }
        }
    }
}
