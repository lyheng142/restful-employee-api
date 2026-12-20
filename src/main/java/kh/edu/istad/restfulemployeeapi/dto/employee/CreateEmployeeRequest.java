package kh.edu.istad.restfulemployeeapi.dto.employee;

import jakarta.validation.constraints.*;
import org.jspecify.annotations.Nullable;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateEmployeeRequest(
        @NotBlank(message = "Name is required")
        @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
        String name,

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        String email,

        @Nullable
        String profileUrl,

        @Positive(message = "Salary must be greater than 0")
        @NotNull(message = "Salary is required")
        BigDecimal salary,

          @NotNull(message = "Hire date is required")
          @PastOrPresent(message = "Hire date can't be in the future")
        LocalDate hireDate,

        @NotBlank(message = "Department is requried")
        String departmentId
) {
}
