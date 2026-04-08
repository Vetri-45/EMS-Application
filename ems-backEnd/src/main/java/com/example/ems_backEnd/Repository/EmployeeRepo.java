package com.example.ems_backEnd.Repository;

import com.example.ems_backEnd.Modal.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface EmployeeRepo extends JpaRepository<Employee , Integer> {

}
