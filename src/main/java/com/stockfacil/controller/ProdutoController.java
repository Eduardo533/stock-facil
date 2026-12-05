package com.stockfacil.controller;
import com.stockfacil.dto.*;
import com.stockfacil.model.Produto;
import com.stockfacil.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.net.URI;
import java.util.List;
import io.swagger.v3.oas.annotations.tags.Tag;
@RestController
@RequestMapping("/produtos")
@Tag(name="Produtos",description="Cadastro e movimentação de mercadorias")
public class ProdutoController {
    private final ProdutoService servico;
    public ProdutoController(ProdutoService servico){this.servico=servico;}
    @PostMapping public ResponseEntity<Produto> cadastrar(@Valid @RequestBody ProdutoDTO dados){
        Produto p=servico.cadastrar(dados); return ResponseEntity.created(URI.create("/produtos/"+p.getId())).body(p);
    }
    @GetMapping public List<Produto> listar(){return servico.listar();}
    @GetMapping("/{id}") public Produto consultar(@PathVariable Long id){return servico.consultar(id);}
    @PutMapping("/{id}") public Produto atualizar(@PathVariable Long id,@Valid @RequestBody ProdutoDTO dados){return servico.atualizar(id,dados);}
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void excluir(@PathVariable Long id){servico.excluir(id);}
    @PatchMapping("/{id}/entrada") public Produto entrada(@PathVariable Long id,@Valid @RequestBody MovimentacaoDTO dados){return servico.movimentar(id,dados.quantidade(),true);}
    @PatchMapping("/{id}/saida") public Produto saida(@PathVariable Long id,@Valid @RequestBody MovimentacaoDTO dados){return servico.movimentar(id,dados.quantidade(),false);}
}
