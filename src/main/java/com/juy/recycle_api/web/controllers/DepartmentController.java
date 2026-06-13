package com.juy.recycle_api.web.controllers;

import com.juy.recycle_api.domain.Department;
import com.juy.recycle_api.repository.DepartmentRepository;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class DepartmentController {

	private final DepartmentRepository repository;

	public DepartmentController(DepartmentRepository repository) {
		super();
		this.repository = repository;
	}

	@GetMapping("/departments")
	public Iterable<Department> getAllDepartments(){
		return repository.findAll();
	}


	@CrossOrigin(origins = "http://localhost:5173")
	@GetMapping("/departments/{province_name}")
	public Iterable<Department> getAllDepartmentsOfAProvince(@PathVariable String province_name){
		return repository.findAllDepartmentsOfAProvince(province_name);
	}

}
