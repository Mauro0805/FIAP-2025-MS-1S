package com.example.demo.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Future;

import lombok.Data;

@Data
public class Voucher {
    @NotBlank(message = "Código é requerido")
    @Pattern(regexp = "^[A-Z0-9]{4,10}$", message = "Código precisa ter entre 4 e 10 letras maiúsculas e números")
    private String code;

    @NotNull(message = "Tipo é requerido")
    private String type;

    @NotNull(message = "Valor é requerido")
    @Positive(message = "Precisa ser positivo")
    private BigDecimal value;

    @NotNull(message = "Compra mínima é requerida")
    @Min(value = 0, message = "Não pode ser negativo")
    private BigDecimal minimumPuchase;

    @NotNull(message = "Valor requerido")
    @Future(message = "Expiração precisa ser futuro")
    private LocalDateTime expiratonDate;

    @NotNull(message = "Limite de uso requerido")
    @Min(value = 1, message = "Precisa ser ao menos 1")
    private Integer usageLimit;

    private Integer usageCount = 0;
}