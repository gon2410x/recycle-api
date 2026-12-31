package com.juy.recycle_api.service;

import com.juy.recycle_api.domain.Department;
import com.juy.recycle_api.repository.DepartmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public Iterable<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public List<Department> getDepartmentsByProvinceId(Long provinceId) {
        return departmentRepository.findAllDepartmentsByProvinceId(provinceId);
    }
}
