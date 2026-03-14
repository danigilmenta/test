
package com.hexaware.springpayrollmanagement.dto;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDTO {
	 @NotNull(message = "Employee ID cannot be null")
	    @Min(value = 1, message = "Employee ID must be greater than 0")
	    private int empId;

	    @NotBlank(message = "Employee name cannot be empty")
	    private String name;

	    @NotNull(message = "Salary cannot be null")
	    
	    private Double basicSalary;

	    @NotNull(message = "Department number cannot be null")
	    private Integer departmentNo;

    public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getDepartmentNo() {
		return departmentNo;
	}
	public void setDepartmentNo(int departmentNo) {
		this.departmentNo = departmentNo;
	}
	public Double getBasicSalary() {
		return basicSalary;
	}
	public void setBasicSalary(double i) {
		this.basicSalary = i;
	}
	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId2) {
		// TODO Auto-generated method stub
		
	}

}
