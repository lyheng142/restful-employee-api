package kh.edu.istad.restfulemployeeapi.mapper;

import kh.edu.istad.restfulemployeeapi.domain.Department;
import kh.edu.istad.restfulemployeeapi.dto.department.CreateDepartmentRequest;
import kh.edu.istad.restfulemployeeapi.dto.department.DepartmentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DepartmentMapper {

    DepartmentResponse toResponse(Department department);

    Department fromCreateRequest(CreateDepartmentRequest request);
}
