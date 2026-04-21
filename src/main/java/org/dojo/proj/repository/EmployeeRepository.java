package org.dojo.proj.repository;

import org.dojo.proj.entity.Employee;
import org.dojo.proj.projection.EmployeeProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByDepartmentId(Long departmentId);

    @Query("SELECT e.firstName || ' ' || e.lastName AS fullName, " +
            "e.position AS position, " +
            "d.name AS departmentName " +
            "FROM Employee e JOIN e.department d")
    List<EmployeeProjection> findAllEmployeeProjections();

    @Query("SELECT e.firstName || ' ' || e.lastName AS fullName, " +
            "e.position AS position, " +
            "d.name AS departmentName " +
            "FROM Employee e JOIN e.department d " +
            "WHERE d.id = :departmentId")
    List<EmployeeProjection> findEmployeeProjectionsByDepartmentId(Long departmentId);
}
