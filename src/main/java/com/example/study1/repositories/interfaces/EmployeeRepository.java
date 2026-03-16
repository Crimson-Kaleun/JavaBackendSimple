package com.example.study1.repositories.interfaces;

import com.example.study1.entity.Employee;
import com.example.study1.entity.EmployeePosition;
import com.example.study1.entity.EmployeeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, String> {

    List<Employee> findByEmployeeNameContainingIgnoreCase(String namePart);

    List<Employee> findByStatus(EmployeeStatus status);

    List<Employee> findByPosition(EmployeePosition position);

    @Query("SELECT e FROM Employee e WHERE e.status IN :statuses")
    List<Employee> findByStatusIn(@Param("statuses") List<EmployeeStatus> statuses);

    @Query("SELECT COUNT(e) > 0 FROM Employee e WHERE e.id = :id AND e.status != 'DISMISSED'")
    boolean existsActiveEmployee(@Param("id") String id);

    @Query(value = "SELECT * FROM employees WHERE employee_name == name",
            nativeQuery = true)
    List<Employee> findByNameWithLevenshtein(@Param("name") String name,
                                             @Param("maxDistance") int maxDistance);



}

