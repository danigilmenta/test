package com.hexaware.springpayrollmanagement.restcontroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hexaware.springpayrollmanagement.dto.DepartmentDTO;
import com.hexaware.springpayrollmanagement.service.IDepartmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private IDepartmentService service;

    @PostMapping("/add")
    public DepartmentDTO addDepartment(@Valid @RequestBody DepartmentDTO dto){
        return service.addDepartment(dto);
    }

    @PutMapping("/update")
    public DepartmentDTO updateDepartment(@RequestBody DepartmentDTO dto){
        return service.updateDepartment(dto);
    }

    @GetMapping("/{id}")
    public DepartmentDTO getDepartmentById(@PathVariable int id){
        return service.getDepartmentById(id);
    }

    @GetMapping("/all")
    public List<DepartmentDTO> getAllDepartments(){
        return service.getAllDepartments();
    }

    @DeleteMapping("/delete/{id}")
    public String deleteDepartment(@PathVariable int id){

        service.deleteDepartment(id);

        return "Department Deleted Successfully";
    }
}