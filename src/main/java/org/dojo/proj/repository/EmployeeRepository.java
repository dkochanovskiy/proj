package org.dojo.proj.repository;

import org.dojo.proj.entity.Employee;
import org.dojo.proj.projection.EmployeeProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    @Query("SELECT CONCAT(e.firstName, ' ', e.lastName) AS fullName FROM Employee e WHERE e.id = :id")
    Optional<EmployeeProjection> findFullNameById(@Param("id") Long id);

    @Query("SELECT e.position AS position FROM Employee e WHERE e.id = :id")
    Optional<EmployeeProjection> findPositionById(@Param("id") Long id);

    @Query("SELECT d.name AS departmentName FROM Employee e JOIN e.department d WHERE e.id = :id")
    Optional<EmployeeProjection> findDepartmentNameById(@Param("id") Long id);
}
