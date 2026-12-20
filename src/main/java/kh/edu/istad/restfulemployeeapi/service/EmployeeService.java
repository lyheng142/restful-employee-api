package kh.edu.istad.restfulemployeeapi.service;

import kh.edu.istad.restfulemployeeapi.domain.Employee;
import kh.edu.istad.restfulemployeeapi.dto.employee.CreateEmployeeRequest;
import kh.edu.istad.restfulemployeeapi.dto.employee.EmployeeResponse;
import kh.edu.istad.restfulemployeeapi.dto.employee.UpdateEmployeeRequest;
import kh.edu.istad.restfulemployeeapi.utils.PageResponse;

import java.math.BigDecimal;
import java.util.List;

public interface EmployeeService {

   PageResponse<EmployeeResponse> findActiveHighEarner(BigDecimal salary, int page, int size);
   List<Employee> findSalaryGreaterThan(BigDecimal salary);
    List<EmployeeResponse> getAll();

    PageResponse<EmployeeResponse> getAllWithPage(int page, int size);

    EmployeeResponse getEmployeeById(String id);

    EmployeeResponse getById(String id);

    EmployeeResponse createEmployee(CreateEmployeeRequest employeeRequest);

    List<EmployeeResponse> bulkCreate(List<CreateEmployeeRequest> createRequests);

    EmployeeResponse updateEmployeeById(String id, UpdateEmployeeRequest updateEmployeeRequest);

    void deleteEmployeeById(String id);

    List<EmployeeResponse> findEmployeeByName(String name);

    void updateEmployeeStatus(String id, Boolean status);

}
