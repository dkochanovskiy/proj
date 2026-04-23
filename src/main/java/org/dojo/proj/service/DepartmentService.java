package org.dojo.proj.service;

import org.dojo.proj.entity.Department;
import org.dojo.proj.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {

        this.departmentRepository = departmentRepository;
    }

    public Department createDepartment(Department department) {

        return departmentRepository.save(department);
    }

    public List<Department> getAllDepartments() {

        return departmentRepository.findAll();
    }

    public Department getDepartmentById(Long id) {

        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Отдел не найден с id: " + id));
    }

    public Department updateDepartment(Long id, Department departmentDetails) {

        Department department = getDepartmentById(id);

        if (departmentDetails.getName() != null && !departmentDetails.getName().trim().isEmpty()) {

            department.setName(departmentDetails.getName());
        }

        return departmentRepository.save(department);
    }

    public void deleteDepartment(Long id) {

        Department department = getDepartmentById(id);

        departmentRepository.delete(department);
    }
}
