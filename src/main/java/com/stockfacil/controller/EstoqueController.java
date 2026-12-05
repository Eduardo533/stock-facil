package com.stockfacil.controller;
import com.stockfacil.dto.ResumoEstoqueDTO;
import com.stockfacil.model.Produto;
import com.stockfacil.service.ProdutoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import io.swagger.v3.oas.annotations.tags.Tag;
@RestController
@RequestMapping("/estoque")
@Tag(name="Estoque",description="Alertas e informações gerenciais")
public class EstoqueController {
    private final ProdutoService servico;
    public EstoqueController(ProdutoService servico){this.servico=servico;}
    @GetMapping("/alertas") public List<Produto> alertas(){return servico.alertas();}
    @GetMapping("/resumo") public ResumoEstoqueDTO resumo(){return servico.resumo();}
}
