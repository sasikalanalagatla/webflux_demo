package com.webflux.reactiveProgramming.controller;

import com.webflux.reactiveProgramming.dto.EmployeeDto;
import com.webflux.reactiveProgramming.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    public EmployeeService employeeService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<EmployeeDto> saveEmployee(@RequestBody EmployeeDto employeeDto){
        return employeeService.saveEmployee(employeeDto);
    }

    @GetMapping("/{employeeId}")
    @ResponseStatus(HttpStatus.FOUND)
    public Mono<EmployeeDto> getEmployee(@PathVariable String employeeId){
        return employeeService.getEmployee(employeeId);
    }

    @GetMapping("/all")
    @ResponseStatus(HttpStatus.FOUND)
    public Flux<EmployeeDto> getEmployees(){
        return employeeService.getEmployees();
    }

    @PutMapping("/update/{id}")
    @ResponseStatus(HttpStatus.OK)
    public Mono<EmployeeDto> updateEmployee(@PathVariable String id, @RequestBody EmployeeDto employeeDto){
        return employeeService.updateEmployee(id,employeeDto);
    }

    @DeleteMapping("delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteEmployee(@PathVariable String id){
        return employeeService.deleteEmployee(id);
    }

}
