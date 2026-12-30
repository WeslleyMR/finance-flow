package com.github.WeslleyMR.backend.mapper;

import com.github.WeslleyMR.backend.domain.entity.Transaction;
import com.github.WeslleyMR.backend.dto.TransactionRequestDTO;
import com.github.WeslleyMR.backend.dto.TransactionResponseDTO;
import org.springframework.stereotype.Component;

@Component //Informa que a classe vai ser gerenciada pelo SpringBoot
public class TransactionMapper {
    public Transaction toEntity(TransactionRequestDTO requestDTO){
        Transaction transaction = new Transaction();

        transaction.setDescription(requestDTO.description());
        transaction.setAmount(requestDTO.amount());
        transaction.setTransationType(requestDTO.type());
        transaction.setDate(requestDTO.date());

        return transaction;
    }

    public TransactionResponseDTO responseDTO(Transaction transaction){
        return new TransactionResponseDTO(
                transaction.getId(),
                transaction.getDescription(),
                transaction.getAmount(),
                transaction.getTransationType(),
                transaction.getDate()
        );
    }
}
