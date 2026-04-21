package org.dojo.proj.controller;

import org.dojo.proj.entity.Employee;
import org.dojo.proj.projection.EmployeeProjection;
import org.dojo.proj.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<?> createEmployee(@RequestBody Employee employee,
                                            @RequestParam Long departmentId) {
        try {

            Employee saved = employeeService.createEmployee(employee, departmentId);

            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllEmployees() {

        try {

            List<Employee> employees = employeeService.getAllEmployees();

            return ResponseEntity.ok(employees);
        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getEmployeeById(@PathVariable Long id) {

        try {

            Employee employee = employeeService.getEmployeeById(id);

            return ResponseEntity.ok(employee);
        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/department/{departmentId}")
    public ResponseEntity<?> getEmployeesByDepartment(@PathVariable Long departmentId) {

        try {

            List<Employee> employees = employeeService.getEmployeesByDepartment(departmentId);

            return ResponseEntity.ok(employees);
        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @GetMapping("/projections")
    public ResponseEntity<?> getAllProjections() {

        List<EmployeeProjection> projections = employeeService.getAllEmployeeProjections();

        if (projections.isEmpty()) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Сотрудники не найдены"));
        }

        return ResponseEntity.ok(projections);
    }

    @GetMapping("/projections/department/{departmentId}")
    public ResponseEntity<?> getProjectionsByDepartment(@PathVariable Long departmentId) {

        List<EmployeeProjection> projections = employeeService.getEmployeeProjectionsByDepartment(departmentId);

        if (projections.isEmpty()) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Сотрудники в отделе не найдены"));
        }

        return ResponseEntity.ok(projections);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {

        try {

            Employee updated = employeeService.updateEmployee(id, employee);

            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @PatchMapping("/{id}/department")
    public ResponseEntity<?> updateEmployeeDepartment(@PathVariable Long id,
                                                      @RequestParam Long departmentId) {

        try {

            Employee updated = employeeService.updateEmployeeDepartment(id, departmentId);

            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Long id) {

        try {

            employeeService.deleteEmployee(id);

            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}
