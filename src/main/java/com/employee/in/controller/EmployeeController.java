package com.employee.in.controller;

import com.employee.in.entity.Employee;
import com.employee.in.service.EmployeeService;
import jakarta.servlet.http.PushBuilder;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

    @PutMapping(value = "/{eid}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long eid,@RequestBody Employee employee){
        Employee emp=employeeService.updateEmployee(eid,employee);
        ResponseEntity<Employee> re=new ResponseEntity<Employee>(emp, HttpStatus.OK);
        return re;

    }


    @GetMapping("/esalary/{esalary}")
    public ResponseEntity<List<Employee>> getEmployeesBySalary(@PathVariable Double esalary){
       List<Employee> allEmployeesBySalary= employeeService.getEmployeesBySalary(esalary);
        ResponseEntity<List<Employee>> re=new ResponseEntity<List<Employee>>(allEmployeesBySalary, HttpStatus.OK);
        return re;
    }

    @GetMapping(value = "/ename/{ename}")
    public ResponseEntity<List<Employee>> getAllEmployeesByName(@PathVariable String ename){

      List<Employee> allEmployees=  employeeService.getAllEmployeesByName(ename);
        ResponseEntity<List<Employee>> re=new ResponseEntity<List<Employee>>(allEmployees, HttpStatus.OK);
        return re;
    }

    @GetMapping(value = "/department/esalary/{department}/{esalary}")
    public ResponseEntity<List<Employee>> getAllEmployeesByName(@PathVariable String department,
                                                                @PathVariable double esalary){

       List<Employee> allEmployees= employeeService.getAllEmployeesByDepartmentAndEsalary(department,esalary);
        ResponseEntity<List<Employee>> re=new ResponseEntity<List<Employee>>(allEmployees, HttpStatus.OK);
        return re;
    }

    @GetMapping(value = "/enames/{ename}")
    public ResponseEntity<List<Employee>> getAllEmployeesLikeName(@PathVariable String ename){

        List<Employee> allEmployees= employeeService.getAllEmployeesLikeNames(ename);
        ResponseEntity<List<Employee>> re=new ResponseEntity<List<Employee>>(allEmployees, HttpStatus.OK);
        return re;
    }




}
