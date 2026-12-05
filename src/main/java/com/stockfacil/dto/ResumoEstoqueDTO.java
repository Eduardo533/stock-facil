package com.stockfacil.dto;
import java.math.BigDecimal;
public record ResumoEstoqueDTO(long produtosCadastrados, long unidadesEmEstoque,
    long produtosComEstoqueBaixo, long produtosEsgotados, BigDecimal valorTotal) {}
