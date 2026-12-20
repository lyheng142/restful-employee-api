package kh.edu.istad.restfulemployeeapi.mapper;

import kh.edu.istad.restfulemployeeapi.domain.Employee;
import kh.edu.istad.restfulemployeeapi.dto.employee.CreateEmployeeRequest;
import kh.edu.istad.restfulemployeeapi.dto.employee.EmployeeResponse;
import kh.edu.istad.restfulemployeeapi.dto.employee.UpdateEmployeeRequest;
import org.mapstruct.*;

@Mapper(componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        uses = {DepartmentMapper.class}
)
public interface EmployeeMapper {

//    Map from Domain to DTO
    @Mapping(target = "departmentId", source = "department.id")
    EmployeeResponse toResponse(Employee employee);

//    Map from DTO  to Domain
    Employee fromCreateEmployeeRequest(CreateEmployeeRequest createEmployeeRequest);

   @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE )
    void updateEntity(
            @MappingTarget Employee employee,
                      UpdateEmployeeRequest updateEmployeeRequest);

}
