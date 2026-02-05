package com.employee.in.repository;

import com.employee.in.entity.Employee;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

//@Repository
public interface EmployeeRepository extends CrudRepository<Employee,Long> {

    // save,findByID,findAll,deleteByID

    List<Employee> findByEsalaryGreaterThan(double esalary);


    // Named Parameter
    @Query("select e from Employee e where e.ename=:ename")
    List<Employee> getAllEmployeesByName(String ename);

    //Positional Parameter
    @Query("select e from Employee e where e.department=?1 or e.esalary=?2")
    List<Employee> getAllEmployeesByDepartmentAndEsalary(String department,double esalary);

    @Query(value = "select * from employee where ename  like ?1%",nativeQuery = true)
    List<Employee> getAllEmployeesLikeName(String ename);


}
