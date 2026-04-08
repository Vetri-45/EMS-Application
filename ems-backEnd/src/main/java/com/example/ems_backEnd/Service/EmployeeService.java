package com.example.ems_backEnd.Service;

import com.example.ems_backEnd.Modal.Employee;
import com.example.ems_backEnd.Repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo employeeRepo;
    public Employee createEmployee(Employee employee) {

        return employeeRepo.save(employee);
    }

    public List<Employee> getEmployees() {

        return employeeRepo.findAll();
    }

    public Employee getEmployeeById(Integer id) {
        return employeeRepo.findById(id).orElseThrow(()->new RuntimeException("Not Found"));


    }

    public String deleteAllEmployees() {
        employeeRepo.deleteAll();

        return "Delete All Users SuccessFully";

    }

    public String deleteEmployeeById(Integer id) {
        if (!employeeRepo.existsById(id)) {
            return "Employee not found with id: " + id;
        }

        employeeRepo.deleteById(id);
        return "Deleted successfully";
    }

    public Employee updateById(Integer id, Employee employee) {
        Employee existing = employeeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        existing.setFirstName(employee.getFirstName());
        existing.setLastName(employee.getLastName());
        existing.setEmail(employee.getEmail());

        return employeeRepo.save(existing);

    }
}

