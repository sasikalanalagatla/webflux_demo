package com.webflux.reactiveProgramming.controller;

import com.webflux.reactiveProgramming.dto.EmployeeDto;
import com.webflux.reactiveProgramming.service.impl.EmployeeServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.BDDMockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Collections;
import java.util.List;

@WebFluxTest(controllers = EmployeeController.class)
class EmployeeControllerTest {

    @MockitoBean
    private EmployeeServiceImpl employeeService;

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void saveEmployee() {
        EmployeeDto employeeDto = new EmployeeDto("1", "first", "last", "email@gmail.com");

        BDDMockito.given(employeeService.saveEmployee(ArgumentMatchers.any(EmployeeDto.class)))
                .willReturn(Mono.just(employeeDto));

        webTestClient.post()
                .uri("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .bodyValue(employeeDto)
                .exchange()
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.firstName").isEqualTo(employeeDto.getFirstName());
    }

    @Test
    void getEmployee() {
        String id = "1";
        EmployeeDto employeeDto = new EmployeeDto(id, "first", "last", "email@gmail.com");

        BDDMockito.given(employeeService.getEmployee(id)).willReturn(Mono.just(employeeDto));

        WebTestClient.ResponseSpec response = webTestClient.get()
                .uri("/api/employees/{id}", Collections.singletonMap("id",id))
                .exchange();

        response.expectStatus().isFound()
                .expectBody()
                .consumeWith(System.out::println)
                .jsonPath("$.firstName").isEqualTo(employeeDto.getFirstName());
    }

    @Test
    void getEmployees() {
        EmployeeDto employeeDto = new EmployeeDto("id", "first", "last", "email@gmail.com");
        List<EmployeeDto> employeeDtos = List.of(employeeDto);
        Flux<EmployeeDto> flux = Flux.fromIterable(employeeDtos);
        BDDMockito.given(employeeService.getEmployees()).willReturn(flux);

        WebTestClient.ResponseSpec response = webTestClient.get()
                .uri("/api/employees/all")
                .accept(MediaType.APPLICATION_JSON)
                .exchange();
        response.expectStatus().isFound()
                .expectBodyList(EmployeeDto.class)
                .consumeWith(System.out::println);
    }

    @Test
    void updateEmployee() {
        String id = "1";
        EmployeeDto employeeDto = new EmployeeDto(id, "first", "last", "email@gmail.com");

        BDDMockito.given(employeeService.updateEmployee(
                ArgumentMatchers.eq(id),
                ArgumentMatchers.any(EmployeeDto.class)
        )).willReturn(Mono.just(employeeDto));

        WebTestClient.ResponseSpec response = webTestClient.put()
                .uri("/api/employees/update/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON)
                .bodyValue(employeeDto)
                .exchange();
        response.expectStatus().isOk()
                .expectBody()
                .consumeWith(System.out::println)
                .jsonPath("$.firstName").isEqualTo(employeeDto.getFirstName());
    }

    @Test
    void deleteEmployee() {
        String id = "id";

        BDDMockito.given(employeeService.deleteEmployee(id)).willReturn(Mono.empty());

        WebTestClient.ResponseSpec response = webTestClient.delete()
                .uri("/api/employees/delete/{id}",id)
                .exchange();

        response.expectStatus().isNoContent()
                .expectBody()
                .consumeWith(System.out::println);
    }
}