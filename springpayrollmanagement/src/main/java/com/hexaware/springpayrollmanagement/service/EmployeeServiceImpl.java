package com.hexaware.springpayrollmanagement.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.springpayrollmanagement.dto.EmployeeDTO;
import com.hexaware.springpayrollmanagement.entity.Department;
import com.hexaware.springpayrollmanagement.entity.Employee;
import com.hexaware.springpayrollmanagement.exception.ResourceNotFoundException;
import com.hexaware.springpayrollmanagement.repo.DepartmentRepo;
import com.hexaware.springpayrollmanagement.repo.EmployeeRepo;

@Service
public class EmployeeServiceImpl implements IEmployeeService {

    @Autowired
    private EmployeeRepo repo;

    @Autowired
    private DepartmentRepo departmentRepo;

    public static EmployeeDTO mapEntity2Dto(Employee emp){

        if(emp == null) return null;

        EmployeeDTO dto = new EmployeeDTO();

        dto.setEmpId(emp.getEmpId());
        dto.setName(emp.getName());
        dto.setBasicSalary(emp.getBasicSalary());

        if(emp.getDepartment()!=null)
            dto.setDepartmentNo(emp.getDepartment().getDepartmentNo());

        return dto;
    }

    @Override
    public EmployeeDTO addEmployee(EmployeeDTO dto){

        Employee emp = new Employee();

        emp.setEmpId(dto.getEmpId());
        emp.setName(dto.getName());
        emp.setBasicSalary(dto.getBasicSalary());

        Department dept = departmentRepo
                .findById(dto.getDepartmentNo())
                .orElse(null);

        emp.setDepartment(dept);

        Employee saved = repo.save(emp);

        return mapEntity2Dto(saved);
    }

    @Override
    public EmployeeDTO updateEmployee(EmployeeDTO dto){

        Employee emp = repo.findById(dto.getEmpId()).orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " ));

        emp.setName(dto.getName());
        emp.setBasicSalary(dto.getBasicSalary());

        Department dept = departmentRepo
                .findById(dto.getDepartmentNo())
                .orElse(null);

        emp.setDepartment(dept);

        return mapEntity2Dto(repo.save(emp));
    }

    @Override
    public EmployeeDTO getEmployeeById(int empId){
    	  Employee emp = repo.findById(empId)
    	            .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id " + empId));

    	    return mapEntity2Dto(emp);
      
        
    }

    @Override
    public List<EmployeeDTO> getAllEmployees(){

        List<EmployeeDTO> dtoList = new ArrayList<>();

        for(Employee emp : repo.findAll()){

            dtoList.add(mapEntity2Dto(emp));
        }

        return dtoList;
    }

    @Override
    public void deleteEmployee(int empId){

        repo.deleteById(empId);
    }
}