package com.stockfacil.dto;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
public record ProdutoDTO(
    @NotBlank @Size(max=120) String nome,
    @Size(max=500) String descricao,
    @Size(max=100) String categoria,
    @NotNull @DecimalMin("0.01") @Digits(integer=12, fraction=2) BigDecimal preco,
    @NotNull @PositiveOrZero Integer quantidade,
    @NotNull @PositiveOrZero Integer estoqueMinimo
) {}
