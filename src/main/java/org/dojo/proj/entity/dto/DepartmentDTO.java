package org.dojo.proj.entity.dto;

import jakarta.validation.constraints.NotBlank;

public record DepartmentDTO(

        @NotBlank(message = "Название отдела обязательно")
        String name
) {
}
