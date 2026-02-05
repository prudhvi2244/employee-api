package com.employee.in.controller;

import com.employee.in.entity.Employee;
import com.employee.in.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    /*
            {
             "ename":"Prudhvi",
             "department":"Training",
             "salary":350000.44
            }
     */

    @PostMapping
    public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee){
            Employee emp=employeeService.saveEmployee(employee);
            ResponseEntity<Employee> re=new ResponseEntity<Employee>(emp, HttpStatus.CREATED);
            return re;
    }

    @DeleteMapping("/{eid}")
    public ResponseEntity<String> deleteEmployee(@PathVariable Long eid){
        employeeService.deleteEmployee(eid);
        String msg="Employee With ID :"+eid+" Deleted !";
        ResponseEntity<String> re=new ResponseEntity<String>(msg, HttpStatus.OK);
        return re;
    }

    @GetMapping("/{eid}")
    public ResponseEntity<Employee> getEmployee(@PathVariable Long eid){
        Employee emp=employeeService.getEmployee(eid);

        ResponseEntity<Employee> re=new ResponseEntity<Employee>(emp, HttpStatus.OK);
        return re;
    }




}
