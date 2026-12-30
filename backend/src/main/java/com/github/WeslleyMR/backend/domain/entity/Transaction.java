package com.github.WeslleyMR.backend.domain.entity;
import com.github.WeslleyMR.backend.domain.enums.TransactionType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "tb_transation")
@Getter
@Setter
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal amount; //BigDecimal permite calcular numeros decimais com mais precisão que o double

    @Enumerated(EnumType.STRING) //Pega uma string equivalente nos Enums
    @Column(nullable = false)
    private TransactionType transationType;

    @Column(nullable = false)
    private LocalDate date;
}
