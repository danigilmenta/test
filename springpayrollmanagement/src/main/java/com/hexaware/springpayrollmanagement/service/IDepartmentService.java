
package com.hexaware.springpayrollmanagement.service;

import java.util.List;
import com.hexaware.springpayrollmanagement.dto.DepartmentDTO;

public interface IDepartmentService {

    DepartmentDTO addDepartment(DepartmentDTO dto);
    
    DepartmentDTO updateDepartment(DepartmentDTO dto);
    
    DepartmentDTO getDepartmentById(int departmentNo);
    List<DepartmentDTO> getAllDepartments();
    
    void deleteDepartment(int departmentNo);
}
