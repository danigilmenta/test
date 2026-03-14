
package com.hexaware.springpayrollmanagement.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hexaware.springpayrollmanagement.entity.Payroll;
import java.util.List;

public interface PayrollRepo extends JpaRepository<Payroll,Integer>{

    List<Payroll> findByEmployeeEmpId(int empId);

}