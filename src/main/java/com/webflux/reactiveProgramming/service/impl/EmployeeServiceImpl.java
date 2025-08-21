package com.webflux.reactiveProgramming.service.impl;

import com.webflux.reactiveProgramming.dto.EmployeeDto;
import com.webflux.reactiveProgramming.entity.Employee;
import com.webflux.reactiveProgramming.mapper.EmployeeMapper;
import com.webflux.reactiveProgramming.repository.EmployeeRepository;
import com.webflux.reactiveProgramming.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    public EmployeeRepository employeeRepository;

    @Override
    public Mono<EmployeeDto> saveEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        Mono<Employee> savedEmployee = employeeRepository.save(employee);
        return savedEmployee.
                map((employeeEntity -> EmployeeMapper.mapToEmployeeDto(employeeEntity)));
    }

    @Override
    public Mono<EmployeeDto> getEmployee(String id) {
        Mono<Employee> employee = employeeRepository.findById(id);
        return employee.
                map((employeeEntity -> EmployeeMapper.mapToEmployeeDto(employeeEntity)));
    }

    @Override
    public Flux<EmployeeDto> getEmployees() {
        Flux<Employee> employees = employeeRepository.findAll();
        return employees.
                map((employee -> EmployeeMapper.mapToEmployeeDto(employee)))
                .switchIfEmpty(Flux.empty());
    }

    @Override
    public Mono<EmployeeDto> updateEmployee(String id, EmployeeDto employeeDto) {
        Mono<Employee> employee = employeeRepository.findById(id);
        Mono<Employee> updatedEmployee = employee.flatMap((existingEmployee)->{
            existingEmployee.setFirstName(employeeDto.getFirstName());
            existingEmployee.setLastName(employeeDto.getLastName());
            existingEmployee.setEmail(employeeDto.getEmail());

            return employeeRepository.save(existingEmployee);
        });
        return updatedEmployee.map(employee1 -> EmployeeMapper.mapToEmployeeDto(employee1));
    }

    @Override
    public Mono<Void> deleteEmployee(String id) {
        return employeeRepository.deleteById(id);
    }
}
