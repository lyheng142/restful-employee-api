package kh.edu.istad.restfulemployeeapi.repository;

import kh.edu.istad.restfulemployeeapi.domain.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, String> {

}
