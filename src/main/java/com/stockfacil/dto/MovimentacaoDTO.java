package com.stockfacil.dto;
import jakarta.validation.constraints.*;
public record MovimentacaoDTO(@NotNull @Positive Integer quantidade) {}
