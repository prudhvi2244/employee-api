package com.employee.in.entity;

import jakarta.persistence.*;

@Entity
//@Table(name = "employee_details")
public class Employee {
    public Long getEid() {
        return eid;
    }

    public void setEid(Long eid) {
        this.eid = eid;
    }

    public String getEname() {
        return ename;
    }

    public void setEname(String ename) {
        this.ename = ename;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Double getEsalary() {
        return esalary;
    }

    public void setEsalary(Double esalary) {
        this.esalary = esalary;
    }

    public Employee(Long eid, String ename, String department, Double esalary) {
        this.eid = eid;
        this.ename = ename;
        this.department = department;
        this.esalary = esalary;
    }

    public Employee(){

    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long eid;
    //@Column(name = "employee_name")
    private String ename;
    private String department;
    private Double esalary;
}
