package org.dojo.proj.service;

import org.dojo.proj.entity.Department;
import org.dojo.proj.entity.Employee;
import org.dojo.proj.projection.EmployeeProjection;
import org.dojo.proj.repository.DepartmentRepository;
import org.dojo.proj.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    public Employee createEmployee(Employee employee, Long departmentId) {

        if (employee.getFirstName() == null || employee.getFirstName().trim().isEmpty()) {

            throw new IllegalArgumentException("Имя обязательно");
        }

        if (employee.getLastName() == null || employee.getLastName().trim().isEmpty()) {

            throw new IllegalArgumentException("Фамилия обязательна");
        }

        if (employee.getPosition() == null || employee.getPosition().trim().isEmpty()) {

            throw new IllegalArgumentException("Должность обязательна");
        }

        if (employee.getSalary() == null || employee.getSalary().compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException("Зарплата должна быть больше 0");
        }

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

    public List<Employee> getEmployeesByDepartment(Long departmentId) {

        return employeeRepository.findByDepartmentId(departmentId);
    }

    public List<EmployeeProjection> getAllEmployeeProjections() {

        return employeeRepository.findAllEmployeeProjections();
    }

    public List<EmployeeProjection> getEmployeeProjectionsByDepartment(Long departmentId) {

        return employeeRepository.findEmployeeProjectionsByDepartmentId(departmentId);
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
}
