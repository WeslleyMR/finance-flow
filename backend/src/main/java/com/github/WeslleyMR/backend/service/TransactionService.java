package com.github.WeslleyMR.backend.service;

import com.github.WeslleyMR.backend.domain.entity.Transaction;
import com.github.WeslleyMR.backend.dto.TransactionResponseDTO;
import com.github.WeslleyMR.backend.dto.TransactionRequestDTO;
import com.github.WeslleyMR.backend.mapper.TransactionMapper;
import com.github.WeslleyMR.backend.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;

    public TransactionService(TransactionRepository transactionRepository,
                              TransactionMapper transactionMapper) {
        this.transactionRepository = transactionRepository;
        this.transactionMapper = transactionMapper;
    }

    public List<TransactionResponseDTO> findAll(){
        return transactionRepository.findAll().stream().map(transactionMapper::responseDTO).toList();
    }

    public TransactionResponseDTO save(TransactionRequestDTO requestDto){
        Transaction transaction = transactionMapper.toEntity(requestDto);

        Transaction savedTransaction = transactionRepository.save(transaction);

        return transactionMapper.responseDTO(savedTransaction);
    }

    public TransactionResponseDTO findById(Long id) {

        Transaction transaction = transactionRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Transação não encontrada"));

        return transactionMapper.responseDTO(transaction);
    }
}
