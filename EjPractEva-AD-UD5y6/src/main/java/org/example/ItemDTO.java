package org.example;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ItemDTO {
    @NotBlank
    private String nombre;

    @NotBlank
    private String categoria;

    @NotNull
    @Min(0)
    private Integer stock;

    @NotNull
    @Min(0)
    private Double precio;
}