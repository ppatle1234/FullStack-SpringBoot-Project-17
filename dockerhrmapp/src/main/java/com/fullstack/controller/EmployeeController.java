package com.fullstack.controller;

import com.fullstack.model.Employee;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

@RestController
@RequestMapping("/api")
@Slf4j
public class EmployeeController {

    List<Employee> employeeList = Stream.of(new Employee(101, "Prashant", 45670.90),
            new Employee(102, "Pranav", 50670.90),
            new Employee(103, "Mihir", 56070.90),
            new Employee(104, "Jatin", 89670.90),
            new Employee(105, "Jatin", 15670.90),
            new Employee(106, "Mayur", 35670.90),
            new Employee(107, "Kunal", 87670.90),
            new Employee(108, "Pranav", 123670.90)).toList();

    @GetMapping("/fetchall")
    public ResponseEntity<List<Employee>> findAll(){
        log.info("ALl Employees : " + employeeList);
        return new ResponseEntity<>(employeeList, HttpStatus.OK);
    }

    @GetMapping("sortbysalary")
    public ResponseEntity<List<Employee>> sortbySalary(){
        return new ResponseEntity<>(employeeList.stream().sorted(Comparator.comparing(Employee::getEmpSalary).reversed()).toList(), HttpStatus.OK);
    }

    @GetMapping("/findbyname/{empName}")
    public ResponseEntity<List<Employee>> findbyName(@PathVariable String empName){
        return new ResponseEntity<>(employeeList.stream().filter(employee -> employee.getEmpName().equals(empName)).toList(), HttpStatus.OK);
    }

    @GetMapping("/findbysalary")
    public ResponseEntity<List<Employee>> findbysalary(){
        return new ResponseEntity<>(employeeList.stream().filter(emp -> emp.getEmpSalary() >= 50000.00).toList(), HttpStatus.OK);
    }
}
