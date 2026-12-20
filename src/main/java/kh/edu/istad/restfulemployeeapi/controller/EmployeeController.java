package kh.edu.istad.restfulemployeeapi.controller;

import jakarta.validation.Valid;
import kh.edu.istad.restfulemployeeapi.dto.employee.CreateEmployeeRequest;
import kh.edu.istad.restfulemployeeapi.dto.employee.EmployeeResponse;
import kh.edu.istad.restfulemployeeapi.dto.employee.UpdateEmployeeRequest;
import kh.edu.istad.restfulemployeeapi.service.EmployeeService;
import kh.edu.istad.restfulemployeeapi.utils.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService service;

    public PageResponse<EmployeeResponse> findActiveHighEarner(
            @RequestParam("salary") BigDecimal salary,
            @RequestParam(defaultValue = "1", required = false)  int page,
             @RequestParam(defaultValue = "1", required = false) int size
    ) {
       return service.findActiveHighEarner(salary, page, size);
    }

    @GetMapping
    public PageResponse<EmployeeResponse> getAllEmployees(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "9") int size) {
        return service.getAllWithPage(page, size);
    }

    @GetMapping("/search")
    public List<EmployeeResponse> searchByName(
            @RequestParam String name

    ) {
        return service.findEmployeeByName(name);
    }

    @GetMapping("/{id}")
    public EmployeeResponse getEmployeeById(
            @PathVariable String id) {
        return service.getEmployeeById(id);
    }

    @PatchMapping("/{id}")
    public EmployeeResponse updateEmployeeById(
            @PathVariable String id,
            @Valid @RequestBody UpdateEmployeeRequest updateEmployeeRequest) {
        return service.updateEmployeeById(id, updateEmployeeRequest);
    }

    @PutMapping("/{id}")
    public void updateEmployeeStatus(@PathVariable String id,
            @RequestParam Boolean isActive) {
        service.updateEmployeeStatus(id, isActive);

    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeResponse createEmployee(
            @Valid @RequestBody CreateEmployeeRequest createRequest) {
        return service.createEmployee(createRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteEmployee(@PathVariable String id) {
        service.deleteEmployeeById(id);
    }

    @PostMapping("/bulkCreate")
    @ResponseStatus(HttpStatus.CREATED)
    public List<EmployeeResponse> bulkCreate(
            @Valid @RequestBody List<CreateEmployeeRequest> createRequests) {
        return service.bulkCreate(createRequests);
    }
}
