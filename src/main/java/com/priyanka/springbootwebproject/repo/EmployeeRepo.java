package com.priyanka.springbootwebproject.repo;

import com.priyanka.springbootwebproject.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepo extends JpaRepository<Employee,Integer> {
}
