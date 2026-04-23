package org.dojo.proj.entity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record EmployeeDTO(

        @NotBlank(message = "Имя обязательно")
        String firstName,

        @NotBlank(message = "Фамилия обязательна")
        String lastName,

        @NotBlank(message = "Должность обязательна")
        String position,

        @Positive
        BigDecimal salary,

        @NotBlank(message = "Имя обязательно")
        Long departmentId,

        @NotBlank(message = "Имя обязательно")
        String departmentName
) {
}
