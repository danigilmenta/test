package com.hexaware.springpayrollmanagement.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.springpayrollmanagement.dto.DepartmentDTO;
import com.hexaware.springpayrollmanagement.entity.Department;
import com.hexaware.springpayrollmanagement.exception.ResourceNotFoundException;
import com.hexaware.springpayrollmanagement.repo.DepartmentRepo;

@Service
public class DepartmentServiceImpl implements IDepartmentService {

    @Autowired
    private DepartmentRepo repo;

    public static DepartmentDTO mapEntity2Dto(Department dept){

        if(dept == null) return null;

        DepartmentDTO dto = new DepartmentDTO();

        dto.setDepartmentNo(dept.getDepartmentNo());
        dto.setDepartmentName(dept.getDepartmentName());

        return dto;
    }

    @Override
    public DepartmentDTO addDepartment(DepartmentDTO dto){

        Department dept = new Department();

        dept.setDepartmentNo(dto.getDepartmentNo());
        dept.setDepartmentName(dto.getDepartmentName());

        return mapEntity2Dto(repo.save(dept));
    }

    @Override
    public DepartmentDTO updateDepartment(DepartmentDTO dto){

        Department dept = repo.findById(dto.getDepartmentNo()).orElseThrow(() -> new ResourceNotFoundException("Department not found "));

        dept.setDepartmentName(dto.getDepartmentName());

        return mapEntity2Dto(repo.save(dept));
    }

    @Override
    public DepartmentDTO getDepartmentById(int departmentNo){

        return mapEntity2Dto(repo.findById(departmentNo).orElse(null));
    }

    @Override
    public List<DepartmentDTO> getAllDepartments(){

        List<DepartmentDTO> list = new ArrayList<>();

        for(Department dept : repo.findAll()){

            list.add(mapEntity2Dto(dept));
        }

        return list;
    }

    @Override
    public void deleteDepartment(int departmentNo){

        repo.deleteById(departmentNo);
    }
}