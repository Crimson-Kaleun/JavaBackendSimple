package com.example.study1.controllers;

import com.example.study1.dto.CreateEmployeeRequest;
import com.example.study1.dto.EmployeeDto;
import com.example.study1.services.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<EmployeeDto> createEmployee(@Valid @RequestBody CreateEmployeeRequest request) {
        EmployeeDto created = employeeService.createEmployee(request);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable String id) {
        EmployeeDto employee = employeeService.getEmployeeById(id);
        return ResponseEntity.ok(employee);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees() {
        List<EmployeeDto> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/active")
    public ResponseEntity<List<EmployeeDto>> getActiveEmployees() {
        List<EmployeeDto> employees = employeeService.getActiveEmployees();
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/search")
    public ResponseEntity<List<EmployeeDto>> searchEmployees(
            @RequestParam String name,
            @RequestParam(defaultValue = "2") int maxDistance) {
        List<EmployeeDto> employees = employeeService.searchEmployeesWithTypos(name, maxDistance);
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/search/simple")
    public ResponseEntity<List<EmployeeDto>> searchEmployeesSimple(
            @RequestParam String namePart) {
        List<EmployeeDto> employees = employeeService.searchEmployeesByName(namePart);
        return ResponseEntity.ok(employees);
    }
}
