package org.dojo.proj.controller;

import jakarta.validation.Valid;
import org.dojo.proj.entity.Department;
import org.dojo.proj.entity.Employee;
import org.dojo.proj.entity.dto.EmployeeDTO;
import org.dojo.proj.projection.EmployeeProjection;
import org.dojo.proj.service.EmployeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {

        this.employeeService = employeeService;
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> createEmployee(@Valid @RequestBody EmployeeDTO employeeDTO) {

        Employee employee = employeeService.convertToEntity(employeeDTO);
        Employee savedEmployee = employeeService.createEmployee(employee, employeeDTO.departmentId());
        EmployeeDTO responseDTO = employeeService.convertToDTO(savedEmployee);

        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {

        List<Employee> employees = employeeService.getAllEmployees();

        return ResponseEntity.ok(employees);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id) {

        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<List<Employee>> getEmployeesByDepartment(@PathVariable Long departmentId) {

        return ResponseEntity.ok(employeeService.getEmployeesByDepartment(departmentId));
    }

    @GetMapping("/projections")
    public ResponseEntity<List<EmployeeProjection>> getAllProjections() {

        return ResponseEntity.ok(employeeService.getAllEmployeeProjections());
    }

    @GetMapping("/projections/department/{departmentId}")
    public ResponseEntity<List<EmployeeProjection>> getProjectionsByDepartment(@PathVariable Long departmentId) {

        return ResponseEntity.ok(employeeService.getEmployeeProjectionsByDepartment(departmentId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDTO> updateEmployee(@PathVariable Long id, @Valid @RequestBody EmployeeDTO employeeDTO) {

        Employee employee = new Employee();
        employee.setFirstName(employeeDTO.firstName());
        employee.setLastName(employeeDTO.lastName());
        employee.setPosition(employeeDTO.position());
        employee.setSalary(employeeDTO.salary());

        if (employeeDTO.departmentId() != null) {

            Department department = new Department();
            department.setId(employeeDTO.departmentId());
            employee.setDepartment(department);
        }

        Employee updatedEmployee = employeeService.updateEmployee(id, employee);

        EmployeeDTO responseDTO = new EmployeeDTO(
                updatedEmployee.getFirstName(),
                updatedEmployee.getLastName(),
                updatedEmployee.getPosition(),
                updatedEmployee.getSalary(),
                updatedEmployee.getDepartment() != null ? updatedEmployee.getDepartment().getId() : null,
                updatedEmployee.getDepartment() != null ? updatedEmployee.getDepartment().getName() : null
        );

        return ResponseEntity.ok(responseDTO);
    }

    @PatchMapping("/{id}/department")
    public ResponseEntity<EmployeeDTO> updateEmployeeDepartment(@PathVariable Long id,
                                                      @RequestParam Long departmentId) {

        Employee updatedEmployee = employeeService.updateEmployeeDepartment(id, departmentId);

        return ResponseEntity.ok(employeeService.convertToDTO(updatedEmployee));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {

        employeeService.deleteEmployee(id);

        return ResponseEntity.noContent().build();
    }
}
