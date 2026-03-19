package com.thinkworks.payrollsystem.dto;

import com.thinkworks.payrollsystem.enums.DepartmentType;

public class Department {
    private int deptId;
    private String deptName;
    private DepartmentType deptType;
    private Employee[] employees;

    public Department(int deptId, String deptName, DepartmentType deptType, Employee[] employees) {
        this.deptId = deptId;
        this.deptName = deptName;
        this.deptType = deptType;
        this.employees = employees;
    }


    public int getDeptId() {
        return deptId;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public DepartmentType getDeptType() {
        return deptType;
    }

    public void setDeptType(DepartmentType deptType) {
        this.deptType = deptType;
    }

    public Employee[] getEmployees() {
        return employees;
    }

    public void setEmployees(Employee[] employees) {
        this.employees = employees;
    }

    public double calculateDepartmentSalary(){
        double totalDepartmentSalary=0;
        for(Employee employee:employees){
            totalDepartmentSalary+=employee.calculateAnnualSalary();
        }
        return totalDepartmentSalary;
    }
}
