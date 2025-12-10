package com.julio.trabalhodevbackend.entity;

import com.julio.trabalhodevbackend.dto.request.PagamentoRequest;

public interface PagamentoInterface {
    void processar(PagamentoRequest request);
}
