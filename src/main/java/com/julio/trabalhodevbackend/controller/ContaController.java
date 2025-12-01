package com.julio.trabalhodevbackend.controller;

import com.julio.trabalhodevbackend.dto.request.CriarContaRequest;
import com.julio.trabalhodevbackend.dto.request.PagamentoRequest;
import com.julio.trabalhodevbackend.dto.response.ContaResponse;
import com.julio.trabalhodevbackend.dto.response.FecharContaResponse;
import com.julio.trabalhodevbackend.service.ContaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contas")
@RequiredArgsConstructor
public class ContaController {

    private final ContaService contaService;

    @PostMapping
    public ResponseEntity<ContaResponse> criar(@Valid @RequestBody CriarContaRequest request) {
        ContaResponse response = contaService.criar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ContaResponse>> listar() {
        List<ContaResponse> contas = contaService.listar();
        return ResponseEntity.ok(contas);
    }

    @PostMapping("/{id}/fechar")
    public ResponseEntity<FecharContaResponse> fechar(
            @PathVariable Long id,
            @Valid @RequestBody PagamentoRequest pagamentoRequest) {
        FecharContaResponse response = contaService.fecharConta(id, pagamentoRequest);
        return ResponseEntity.ok(response);
    }
}
