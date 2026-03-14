
package com.hexaware.springpayrollmanagement.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.hexaware.springpayrollmanagement.dto.DepartmentDTO;

@SpringBootTest
class DepartmentServiceImplTest {

    private static final Logger log = LogManager.getLogger(DepartmentServiceImplTest.class);

    @Autowired
    IDepartmentService service;



    @Test
    void testAddDepartment() {

        DepartmentDTO d = new DepartmentDTO();

        d.setDepartmentNo(1);
        d.setDepartmentName("IT");

        DepartmentDTO d1 = service.addDepartment(d);

        log.info("Department Added");

        assertEquals("IT", d1.getDepartmentName());
    }
}
