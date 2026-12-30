package com.github.WeslleyMR.backend.dto;

import com.github.WeslleyMR.backend.domain.enums.TransactionType;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TransactionRequestDTO(
        @NotBlank(message = "A descrição é obrigatória")
        @Size(max = 255, message = "A descrição está muito longa")
        String description,
        @NotNull(message = "O valor é obrigatório")
        @Positive(message = "O valor deve ser maior que zero")
        @Digits(integer = 13, fraction = 2, message = "Valor monetário inválido")
        BigDecimal amount,
        @NotNull(message = "O tipo é obrigatório")
        TransactionType type,
        @NotNull(message = "A data é obrigatória")
        LocalDate date
) {
}
