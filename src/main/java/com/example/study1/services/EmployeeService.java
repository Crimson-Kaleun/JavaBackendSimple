package com.example.study1.services;

import com.example.study1.dto.CreateEmployeeRequest;
import com.example.study1.dto.EmployeeDto;
import com.example.study1.entity.Employee;
import com.example.study1.entity.EmployeeStatus;
import com.example.study1.repositories.interfaces.EmployeeRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Transactional
    public EmployeeDto createEmployee(CreateEmployeeRequest request) {
        Employee employee = new Employee();
        employee.setEmployeeName(request.getEmployeeName());
        employee.setId(employee.getNewId());

        if (request.getStatus() != null) {
            employee.setStatus(request.getStatus());
        }

        if (request.getPosition() != null) {
            employee.setPosition(request.getPosition());
        }

        Employee savedEmployee = employeeRepository.save(employee);
        return convertToDto(savedEmployee);
    }

    @Transactional
    public EmployeeDto getEmployeeById(String id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
        return convertToDto(employee);
    }

    @Transactional
    public List<EmployeeDto> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public List<EmployeeDto> getActiveEmployees() {
        return employeeRepository.findByStatusIn(List.of(EmployeeStatus.WORKING, EmployeeStatus.TRIAL))
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public List<EmployeeDto> searchEmployeesByName(String namePart) {
        return employeeRepository.findByEmployeeNameContainingIgnoreCase(namePart)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public List<EmployeeDto> searchEmployeesWithTypos(String name, int maxDistance) {
        return employeeRepository.findByNameWithLevenshtein(name, maxDistance)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public boolean isEmployeeAvailableForAssignment(String employeeId) {
        return employeeRepository.existsActiveEmployee(employeeId);
    }

    private EmployeeDto convertToDto(Employee employee) {
        EmployeeDto dto = new EmployeeDto();
        dto.setId(employee.getId());
        dto.setEmployeeName(employee.getEmployeeName());
        dto.setStatus(employee.getStatus());
        dto.setPosition(employee.getPosition());
        dto.setCreationDate(employee.getCreationDate());
        return dto;
    }
}
