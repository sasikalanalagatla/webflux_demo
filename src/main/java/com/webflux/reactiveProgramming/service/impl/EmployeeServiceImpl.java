package com.webflux.reactiveProgramming.service.impl;

import com.webflux.reactiveProgramming.dto.EmployeeDto;
import com.webflux.reactiveProgramming.entity.Employee;
import com.webflux.reactiveProgramming.mapper.EmployeeMapper;
import com.webflux.reactiveProgramming.repository.EmployeeRepository;
import com.webflux.reactiveProgramming.service.EmployeeService;
import com.webflux.reactiveProgramming.service.RedisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private RedisService redisService;

    private static final String EMPLOYEE_KEY_PREFIX = "employee:";

    @Override
    public Mono<EmployeeDto> saveEmployee(EmployeeDto employeeDto) {
        Employee employee = EmployeeMapper.mapToEmployee(employeeDto);
        return employeeRepository.save(employee)
                .map(EmployeeMapper::mapToEmployeeDto)
                .flatMap(saved -> redisService.save(EMPLOYEE_KEY_PREFIX + saved.getId(), saved, 3600)
                        .thenReturn(saved));
    }

    @Override
    public Mono<EmployeeDto> getEmployee(String id) {
        String key = EMPLOYEE_KEY_PREFIX + id;

        return redisService.get(key)
                .switchIfEmpty(employeeRepository.findById(id)
                        .map(EmployeeMapper::mapToEmployeeDto)
                        .flatMap(emp -> redisService.save(key, emp, 3600).thenReturn(emp)));
    }

    @Override
    public Flux<EmployeeDto> getEmployees() {
        return employeeRepository.findAll()
                .map(EmployeeMapper::mapToEmployeeDto);
    }

    @Override
    public Mono<EmployeeDto> updateEmployee(String id, EmployeeDto employeeDto) {
        return employeeRepository.findById(id)
                .flatMap(existingEmployee -> {
                    existingEmployee.setFirstName(employeeDto.getFirstName());
                    existingEmployee.setLastName(employeeDto.getLastName());
                    existingEmployee.setEmail(employeeDto.getEmail());
                    return employeeRepository.save(existingEmployee);
                })
                .map(EmployeeMapper::mapToEmployeeDto)
                .flatMap(updated -> redisService.save(EMPLOYEE_KEY_PREFIX + updated.getId(), updated, 3600)
                        .thenReturn(updated));
    }

    @Override
    public Mono<Void> deleteEmployee(String id) {
        return employeeRepository.deleteById(id)
                .then(redisService.delete(EMPLOYEE_KEY_PREFIX + id).then());
    }
}