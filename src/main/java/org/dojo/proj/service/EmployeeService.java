package org.dojo.proj.service;

import org.dojo.proj.entity.Department;
import org.dojo.proj.entity.Employee;
import org.dojo.proj.entity.dto.EmployeeDTO;
import org.dojo.proj.projection.EmployeeProjection;
import org.dojo.proj.repository.DepartmentRepository;
import org.dojo.proj.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {

        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public Employee createEmployee(Employee employee, Long departmentId) {

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Отдел не найден с id: " + departmentId));

        employee.setDepartment(department);

        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees() {

        List<Employee> employees = employeeRepository.findAll();

        if (employees.isEmpty()) {

            throw new RuntimeException("Нет ни одного сотрудника");
        }

        return employees;
    }

    public Employee getEmployeeById(Long id) {

        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Сотрудник не найден с id: " + id));
    }

    public String getEmployeeFullName(Long id) {

        EmployeeProjection projection = employeeRepository.findFullNameById(id)
                .orElseThrow(() -> new RuntimeException("Сотрудник не найден"));

        return projection.getFullName();
    }

    public String getEmployeePosition(Long id) {

        EmployeeProjection projection = employeeRepository.findPositionById(id)
                .orElseThrow(() -> new RuntimeException("Сотрудник не найден"));

        return projection.getPosition();
    }

    public String getEmployeeDepartmentName(Long id) {

        EmployeeProjection projection = employeeRepository.findDepartmentNameById(id)
                .orElseThrow(() -> new RuntimeException("Сотрудник не найден"));

        return projection.getDepartmentName();
    }

    public Employee updateEmployee(Long id, Employee employeeDetails) {

        Employee employee = getEmployeeById(id);

        if (employeeDetails.getFirstName() != null && !employeeDetails.getFirstName().trim().isEmpty()) {

            employee.setFirstName(employeeDetails.getFirstName());
        }

        if (employeeDetails.getLastName() != null && !employeeDetails.getLastName().trim().isEmpty()) {

            employee.setLastName(employeeDetails.getLastName());
        }

        if (employeeDetails.getPosition() != null && !employeeDetails.getPosition().trim().isEmpty()) {

            employee.setPosition(employeeDetails.getPosition());
        }

        if (employeeDetails.getSalary() != null && employeeDetails.getSalary().compareTo(BigDecimal.ZERO) > 0) {

            employee.setSalary(employeeDetails.getSalary());
        }

        return employeeRepository.save(employee);
    }

    public Employee updateEmployeeDepartment(Long employeeId, Long newDepartmentId) {

        Employee employee = getEmployeeById(employeeId);

        Department department = departmentRepository.findById(newDepartmentId)
                .orElseThrow(() -> new RuntimeException("Отдел не найден с id: " + newDepartmentId));

        employee.setDepartment(department);

        return employeeRepository.save(employee);
    }

    public void deleteEmployee(Long id) {

        Employee employee = getEmployeeById(id);

        employeeRepository.delete(employee);
    }

    public Employee convertToEntity(EmployeeDTO dto) {

        Employee employee = new Employee();
        employee.setFirstName(dto.firstName());
        employee.setLastName(dto.lastName());
        employee.setPosition(dto.position());
        employee.setSalary(dto.salary());

        return employee;
    }

    public EmployeeDTO convertToDTO(Employee employee) {

        return new EmployeeDTO(
                employee.getFirstName(),
                employee.getLastName(),
                employee.getPosition(),
                employee.getSalary(),
                employee.getDepartment() != null ? employee.getDepartment().getId() : null,
                employee.getDepartment() != null ? employee.getDepartment().getName() : null
        );
    }
}
