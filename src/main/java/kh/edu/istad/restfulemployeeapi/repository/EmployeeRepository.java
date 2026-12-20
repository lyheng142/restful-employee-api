package kh.edu.istad.restfulemployeeapi.repository;

import kh.edu.istad.restfulemployeeapi.domain.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, String> {

    Page<Employee> findActiveHighEarner(@Param("salary") BigDecimal salary, Pageable pageable);

    boolean existsByEmail(String email);

    List<Employee> findByNameStartingWithIgnoreCase(String name);

    // Native SQL
    @Query(value = "select * from employees where name = :name ", nativeQuery = true)
    Optional<Employee> getByName(@Param("name") String name);

    // JPQL
    @Query(value = "select e from Employee e where e.hireDate =:hireDate")
    Optional<Employee> getById(@Param("hireDate") LocalDate hireDate);

    @Modifying
    @Query(value = "update Employee e set e.isActive = :status where e.id = :id")
    void updateEmployeeStatus(@Param("id") String id, @Param("status") Boolean status);
}
