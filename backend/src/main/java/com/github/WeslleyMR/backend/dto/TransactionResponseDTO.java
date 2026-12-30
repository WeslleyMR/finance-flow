package com.github.WeslleyMR.backend.dto;

import com.github.WeslleyMR.backend.domain.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;

//record é utilizado para transporte de dados, em vez de usar o metodo convencional, utilizo esse para evitar de fazer getters e setters
public record TransactionResponseDTO(
        Long id,
        String description,
        BigDecimal amount,
        TransactionType type,
        LocalDate date
) {
}
