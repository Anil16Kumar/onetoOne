package com.Employee.Service.Impl;

import com.Employee.Entity.Employee;
import com.Employee.Repository.EmployeeRepository;
import com.Employee.Service.EmployeeService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @Override
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id).orElseThrow(()->new RuntimeException("Employee with id: "+id+" NOT FOUND!!"));
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @Override
    public Employee updateEmployee(Long id, Employee employee) {

        Employee existingEmployee=employeeRepository.findById(id).orElseThrow(()->new RuntimeException("Employee with id: "+id+" NOT FOUND!!"));
        existingEmployee.setAddress(employee.getAddress());
        existingEmployee.setName(employee.getName());
        existingEmployee.setSalary(employee.getSalary());
        return employeeRepository.save(existingEmployee);
    }

    @Override
    public void deleteEmployee(Long id) {
        Employee employee=employeeRepository.findById(id).orElseThrow(()->new RuntimeException("Employee with id: "+id+" NOT FOUND!!"));
        employeeRepository.deleteById(id);
    }
}
