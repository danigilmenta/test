package com.hexaware.springpayrollmanagement.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexaware.springpayrollmanagement.entity.LeaveRequest;

public interface LeaveRequestRepo extends JpaRepository<LeaveRequest,Integer>{

    List<LeaveRequest> findByStatus(String status);

}