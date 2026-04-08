package com.example.ems_backEnd.Controller;

import com.example.ems_backEnd.Modal.Employee;
import com.example.ems_backEnd.Service.EmployeeService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;


    @PostMapping("/employees")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee){
        return new ResponseEntity<>(employeeService.createEmployee(employee),HttpStatus.CREATED);
    }

    @GetMapping("/employees")
    public List<Employee> getEmployees(){
        return employeeService.getEmployees();
    }

    @GetMapping("/employees/{id}")

    public ResponseEntity<Employee> getEmployeeById(@PathVariable Integer id){
        return new ResponseEntity<>(employeeService.getEmployeeById(id),HttpStatus.ACCEPTED);
    }

    @DeleteMapping("/employees")

    public ResponseEntity<String> deleteAllEmployee(){
        return new ResponseEntity<>(employeeService.deleteAllEmployees(),HttpStatus.GONE);
    }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<String> deleteEmployeeById(@PathVariable Integer id){
        return ResponseEntity.ok(employeeService.deleteEmployeeById(id));
    }

    @PutMapping("/employees/{id}")
    public Employee updateById(@PathVariable Integer id, @RequestBody Employee employee){
        return employeeService.updateById(id,employee);
    }

}
