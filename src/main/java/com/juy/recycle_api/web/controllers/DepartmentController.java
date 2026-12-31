package com.juy.recycle_api.web.controllers;

import com.juy.recycle_api.domain.Department;
import com.juy.recycle_api.service.DepartmentService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class DepartmentController {

	private final DepartmentService departmentService;

	public DepartmentController(DepartmentService departmentService) {
		super();
		this.departmentService = departmentService;
	}

	@GetMapping("/departments")
	public Iterable<Department> getAllDepartments(){
		return departmentService.getAllDepartments();
	}


	@CrossOrigin(origins = "http://localhost:5173")
	@GetMapping("/departments/{provinceId}")
	public Iterable<Department> getAllDepartmentsOfAProvince(@PathVariable("provinceId") Long provinceId){
		return departmentService.getDepartmentsByProvinceId(provinceId);
	}

}
