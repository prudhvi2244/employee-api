package com.employee.in.service;

import com.employee.in.entity.Employee;
import com.employee.in.exceptions.EmployeeNotFoundException;
import com.employee.in.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class EmployeeServiceImpl implements EmployeeService {

    private EmployeeRepository employeeRepository;

    @Autowired
    public void setEmployeeRepository(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    /*
    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {

        this.employeeRepository = employeeRepository;
    }
    */


    @Override
    public Employee saveEmployee(Employee employee) {
        Employee emp=employeeRepository.save(employee);
        return emp;
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> allEmployees= (List<Employee>)employeeRepository.findAll();
        return allEmployees;
    }

    @Override
    public Employee getEmployee(Long eid) {
        String msg="Employee With ID :"+eid+" Not Availble";
        Employee emp=employeeRepository.findById(eid).orElseThrow(()->new EmployeeNotFoundException(msg));
        return emp;
    }

    @Override
    public void deleteEmployee(Long eid) {
        Employee emp=getEmployee(eid);
        employeeRepository.deleteById(emp.getEid());

    }

    @Override
    public Employee updateEmployee(Long eid, Employee employee) {
        // fetch object by id
       Employee existingEmployee= getEmployee(eid);
       existingEmployee.setEname(employee.getEname());
       existingEmployee.setDepartment(employee.getDepartment());
       existingEmployee.setEsalary(employee.getEsalary());

       Employee emp=employeeRepository.save(existingEmployee);

        return emp;
    }

    @Override
    public List<Employee> getEmployeesBySalary(double salary) {
        return employeeRepository.findByEsalaryGreaterThan(salary);
    }

    @Override
    public List<Employee> getAllEmployeesByName(String ename) {

        return employeeRepository.getAllEmployeesByName(ename);

    }

    @Override
    public List<Employee> getAllEmployeesByDepartmentAndEsalary(String department, double esalary) {
        return employeeRepository.getAllEmployeesByDepartmentAndEsalary(department,esalary);
    }

    @Override
    public List<Employee> getAllEmployeesLikeNames(String ename) {

        return employeeRepository.getAllEmployeesLikeName(ename);
    }
}
