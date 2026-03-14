
package com.hexaware.springpayrollmanagement.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hexaware.springpayrollmanagement.entity.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Integer> {

}