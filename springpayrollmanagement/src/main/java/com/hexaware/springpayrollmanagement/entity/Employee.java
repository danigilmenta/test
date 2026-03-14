package com.hexaware.springpayrollmanagement.entity;


import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name="employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int empId;

    private String name;

    private Double basicSalary;

    @ManyToOne
    @JoinColumn(name="department_no")
    private Department department;

    @OneToMany(mappedBy="employee")
    private List<Payroll> payrolls;

    @OneToMany(mappedBy="employee")
    private List<LeaveRequest> leaves;

    public Employee() {
    }
    

    public Employee(int empId,String name,Double basicSalary,Department department){
        this.empId=empId;
        this.name=name;
        this.basicSalary=basicSalary;
        this.department=department;
    }
	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Double getBasicSalary() {
		return basicSalary;
	}

	public void setBasicSalary(Double basicSalary) {
		this.basicSalary = basicSalary;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public List<Payroll> getPayrolls() {
		return payrolls;
	}

	public void setPayrolls(List<Payroll> payrolls) {
		this.payrolls = payrolls;
	}

	public List<LeaveRequest> getLeaves() {
		return leaves;
	}

	public void setLeaves(List<LeaveRequest> leaves) {
		this.leaves = leaves;
	}
}