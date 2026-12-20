package kh.edu.istad.restfulemployeeapi.service;

import kh.edu.istad.restfulemployeeapi.dto.department.CreateDepartmentRequest;
import kh.edu.istad.restfulemployeeapi.dto.department.DepartmentResponse;

import java.util.List;

public interface DepartmentService {

    List<DepartmentResponse> getAllDepartment();

    DepartmentResponse getDepartmentById(String id);

    DepartmentResponse createDepartment(CreateDepartmentRequest request);

    void updateStatusById(String id, Boolean isActive);
}
