package com.employee.in.service;

import com.employee.in.entity.Employee;

import java.util.List;

public interface EmployeeService {

    Employee saveEmployee(Employee employee);
    List<Employee> getAllEmployees();
    Employee getEmployee(Long eid);
    void deleteEmployee(Long eid);
    Employee updateEmployee(Long eid,Employee employee);
    List<Employee> getEmployeesBySalary(double salary);
    List<Employee> getAllEmployeesByName(String ename);
    List<Employee> getAllEmployeesByDepartmentAndEsalary(String department,double esalary);
    List<Employee> getAllEmployeesLikeNames(String ename);
}
