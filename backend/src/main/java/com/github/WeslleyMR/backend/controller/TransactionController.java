package com.github.WeslleyMR.backend.controller;

import com.github.WeslleyMR.backend.domain.entity.Transaction;
import com.github.WeslleyMR.backend.dto.TransactionRequestDTO;
import com.github.WeslleyMR.backend.dto.TransactionResponseDTO;
import com.github.WeslleyMR.backend.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public List<TransactionResponseDTO> findAll(){
        return transactionService.findAll();
    }

    @PostMapping
    public ResponseEntity<TransactionResponseDTO> save(
            @RequestBody @Valid TransactionRequestDTO requestDTO){ //O @Valid verifica as restrições colocadas anteriormente
        TransactionResponseDTO response = transactionService.save(requestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
