package com.webflux.reactiveProgramming.service;

import com.webflux.reactiveProgramming.dto.EmployeeDto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface EmployeeService {

    Mono<EmployeeDto> saveEmployee(EmployeeDto employeeDto);
    Mono<EmployeeDto> getEmployee(String id);
    Flux<EmployeeDto> getEmployees();
    Mono<EmployeeDto> updateEmployee(String id, EmployeeDto employeeDto);
    Mono<Void> deleteEmployee(String id);
}
