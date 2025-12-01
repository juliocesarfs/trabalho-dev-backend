package com.julio.trabalhodevbackend.controller;

import com.julio.trabalhodevbackend.dto.request.CriarPedidoRequest;
import com.julio.trabalhodevbackend.dto.response.PedidoResponse;
import com.julio.trabalhodevbackend.dto.response.RelatorioResponse;
import com.julio.trabalhodevbackend.service.PedidoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;

    @PostMapping
    public ResponseEntity<PedidoResponse> criar(@Valid @RequestBody CriarPedidoRequest request) {
        PedidoResponse response = pedidoService.criar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponse>> listar() {
        List<PedidoResponse> pedidos = pedidoService.listar();
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/relatorio")
    public ResponseEntity<RelatorioResponse> relatorio(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataInicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataFim) {
        RelatorioResponse relatorio = pedidoService.relatorioPerioudo(dataInicio, dataFim);
        return ResponseEntity.ok(relatorio);
    }
}
