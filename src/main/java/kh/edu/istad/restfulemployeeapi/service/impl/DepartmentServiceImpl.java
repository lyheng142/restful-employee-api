package kh.edu.istad.restfulemployeeapi.service.impl;

import jakarta.transaction.Transactional;
import kh.edu.istad.restfulemployeeapi.domain.Department;
import kh.edu.istad.restfulemployeeapi.dto.department.CreateDepartmentRequest;
import kh.edu.istad.restfulemployeeapi.dto.department.DepartmentResponse;
import kh.edu.istad.restfulemployeeapi.mapper.DepartmentMapper;
import kh.edu.istad.restfulemployeeapi.repository.DepartmentRepository;
import kh.edu.istad.restfulemployeeapi.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    public List<DepartmentResponse> getAllDepartment() {
        return departmentRepository.findAll()
                .stream()
                .map(departmentMapper::toResponse)
                .toList();
    }

    @Override
    public DepartmentResponse getDepartmentById(String id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(
                        () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department has not been found")
                );
        return departmentMapper.toResponse(department);
    }

    @Override
    public DepartmentResponse createDepartment(CreateDepartmentRequest request) {
        Department department = departmentMapper.fromCreateRequest(request);
        department.setIsActive(Boolean.TRUE);
        department = departmentRepository.save(department);
        return departmentMapper.toResponse(department);
    }

    @Transactional
    @Override
    public void updateStatusById(String id, Boolean isActive) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(
                        () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Department has not been found")
                );
        department.setIsActive(isActive);
        if (department.getEmployees() != null) {
            department.getEmployees()
                    .forEach(employee -> employee.setIsActive(isActive));
        }
        departmentRepository.save(department);
    }
}
