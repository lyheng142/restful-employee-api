package kh.edu.istad.restfulemployeeapi.controller;

import jakarta.validation.Valid;
import kh.edu.istad.restfulemployeeapi.dto.department.CreateDepartmentRequest;
import kh.edu.istad.restfulemployeeapi.dto.department.DepartmentResponse;
import kh.edu.istad.restfulemployeeapi.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    @GetMapping
    public List<DepartmentResponse> getAll() {
        return departmentService.getAllDepartment();
    }

    @GetMapping("/{id}")
    public DepartmentResponse getDepartmentById(@PathVariable String id) {
        return departmentService.getDepartmentById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DepartmentResponse createDepartment(
            @Valid @RequestBody CreateDepartmentRequest request
    ) {
        return departmentService.createDepartment(request);
    }

    @PutMapping("/{id}/status")
    public void updateDepartmentStatus(
            @PathVariable String id,
            @RequestParam Boolean isActive
    ) {
        departmentService.updateStatusById(id, isActive);
    }

}
