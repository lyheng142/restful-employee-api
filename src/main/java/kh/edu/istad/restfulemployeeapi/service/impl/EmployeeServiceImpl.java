package kh.edu.istad.restfulemployeeapi.service.impl;

import jakarta.transaction.Transactional;
import kh.edu.istad.restfulemployeeapi.domain.Department;
import kh.edu.istad.restfulemployeeapi.domain.Employee;
import kh.edu.istad.restfulemployeeapi.dto.employee.CreateEmployeeRequest;
import kh.edu.istad.restfulemployeeapi.dto.employee.EmployeeResponse;
import kh.edu.istad.restfulemployeeapi.dto.employee.UpdateEmployeeRequest;
import kh.edu.istad.restfulemployeeapi.mapper.EmployeeMapper;
import kh.edu.istad.restfulemployeeapi.repository.DepartmentRepository;
import kh.edu.istad.restfulemployeeapi.repository.EmployeeRepository;
import kh.edu.istad.restfulemployeeapi.service.EmployeeService;
import kh.edu.istad.restfulemployeeapi.utils.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;
    private final EmployeeMapper mapper;
    private final DepartmentRepository departmentRepository;



    @Override
    public PageResponse<EmployeeResponse> findActiveHighEarner(BigDecimal salary, int page, int size) {

        if(page < 1 || size <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Insufficient page request");
        }

        Pageable pageable = PageRequest.of(page - 1, size);

        Page<Employee> employees = repository.findActiveHighEarner(salary, pageable);

        return PageResponse.<EmployeeResponse>builder()
                .content(employees.map(mapper::toResponse).toList())
                .size(employees.getSize())
                .totalPages(employees.getTotalPages())
                .pageNumber(page)
                .totalElements(employees.getTotalElements())
                .build();
    }


    @Override
    public List<EmployeeResponse> getAll() {
        List<Employee> employees = repository.findAll();
        return employees
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Override
    public EmployeeResponse getEmployeeById(String id) {
        Employee emp = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
        return mapper.toResponse(emp);
    }

    @Override
    public EmployeeResponse createEmployee(CreateEmployeeRequest employeeRequest) {
        Employee employee = buildNewEmployee(employeeRequest, new HashMap<>(), new HashSet<>());
        repository.save(employee);
        return mapper.toResponse(employee);
    }

    @Transactional
    @Override
    public EmployeeResponse updateEmployeeById(String id, UpdateEmployeeRequest updateEmployeeRequest) {
        Employee foundEmployee = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
        if (updateEmployeeRequest.email() != null
                && !updateEmployeeRequest.email().equals(foundEmployee.getEmail())
                && repository.existsByEmail(updateEmployeeRequest.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        mapper.updateEntity(foundEmployee, updateEmployeeRequest);
        return mapper.toResponse(foundEmployee);
    }

    @Override
    public void deleteEmployeeById(String id) {
        checkIdExist(id);
        repository.deleteById(id);
    }

    @Override
    public List<EmployeeResponse> findEmployeeByName(String name) {
        List<Employee> employees = repository
                .findByNameStartingWithIgnoreCase(name);

        return employees.stream()
                .map(mapper::toResponse)
                .toList();
    }

    @Transactional
    @Override
    public void updateEmployeeStatus(String id, Boolean status) {
        checkIdExist(id);
        repository.updateEmployeeStatus(id, status);
    }

    @Override
    public EmployeeResponse getById(String id) {
        return getEmployeeById(id);
    }

    private void checkIdExist(String id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found");
        }
    }

    @Override
    public PageResponse<EmployeeResponse> getAllWithPage(int page, int size) {

        if (page < 0 || size < 1) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Page must be >= 0 and size must be >= 1");
        }
        Pageable pageable = PageRequest.of(page, size);

        Page<Employee> employees = repository.findAll(pageable);

        return PageResponse.<EmployeeResponse>builder()
                .content(employees.getContent().stream().map(mapper::toResponse).toList())
                .pageNumber(employees.getNumber())
                .size(employees.getSize())
                .totalElements(employees.getTotalElements())
                .totalPages(employees.getTotalPages())
                .build();
    }

    @Transactional
    @Override
    public List<EmployeeResponse> bulkCreate(List<CreateEmployeeRequest> createRequests) {
        if (createRequests == null || createRequests.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Employee list must not be empty");
        }

        Map<String, Department> departmentCache = new HashMap<>();
        Set<String> seenEmails = new HashSet<>();
        List<Employee> employees = new ArrayList<>(createRequests.size());

        for (CreateEmployeeRequest request : createRequests) {
            employees.add(buildNewEmployee(request, departmentCache, seenEmails));
        }

        return repository.saveAll(employees)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    private Employee buildNewEmployee(
            CreateEmployeeRequest request,
            Map<String, Department> departmentCache,
            Set<String> seenEmails) {
        Department existDepartment = departmentCache.computeIfAbsent(
                request.departmentId(),
                deptId -> departmentRepository.findById(deptId)
                        .orElseThrow(() -> new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Department has not been found"))
        );

        if (!seenEmails.add(request.email()) || repository.existsByEmail(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists: " + request.email());
        }

        Employee employee = mapper.fromCreateEmployeeRequest(request);
        employee.setIsActive(Boolean.TRUE);
        employee.setDepartment(existDepartment);
        return employee;
    }



    @Override
    public List<Employee> findSalaryGreaterThan(BigDecimal salary) {
        return List.of();
    }
}
