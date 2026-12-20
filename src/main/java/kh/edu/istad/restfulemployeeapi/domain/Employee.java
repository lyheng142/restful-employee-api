package kh.edu.istad.restfulemployeeapi.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import kh.edu.istad.restfulemployeeapi.domain.audit.AuditTable;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "employees")
@NamedQuery(
        name = "Employee.findActiveHighEarner",
        query = """
            select e from Employee e 
            where e.isActive = true
            and e.salary > :salary
"""
)


public class Employee extends AuditTable {

   @Id
   @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @Column(
            nullable = false
    )

    private String name;
    @Column(
            nullable = false,
            unique = true
    )

    private String email;

    private String profileUrl;

    @Column(nullable = false,
    check = @CheckConstraint(
            constraint = "salary > 0"
    ),
         precision = 10,
            scale = 2
    )

    private BigDecimal salary;

    private LocalDate hireDate;

    private Boolean isActive;

 @ManyToOne
 @JoinColumn(
         name = "department_id",
         referencedColumnName = "id"

 )
 private Department department;

}
