package com.stockfacil.service;
import com.stockfacil.dto.*;
import com.stockfacil.model.Produto;
import com.stockfacil.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.data.domain.Sort;
import java.util.List;
import java.math.BigDecimal;
@Service
@Transactional(readOnly=true)
public class ProdutoService {
    private final ProdutoRepository repositorio;
    public ProdutoService(ProdutoRepository repositorio){this.repositorio=repositorio;}
    @Transactional public Produto cadastrar(ProdutoDTO dados){return repositorio.save(new Produto(dados));}
    public List<Produto> listar(){return repositorio.findAll(Sort.by("id"));}
    public Produto consultar(Long id){return repositorio.findById(id).orElseThrow(()->naoEncontrado(id));}
    private ResponseStatusException naoEncontrado(Long id){return new ResponseStatusException(HttpStatus.NOT_FOUND,"Produto não encontrado: "+id);}
    private Produto bloquear(Long id){return repositorio.buscarParaAlteracao(id).orElseThrow(()->naoEncontrado(id));}
    @Transactional public Produto atualizar(Long id, ProdutoDTO dados){Produto p=bloquear(id); p.atualizar(dados); return repositorio.save(p);}
    @Transactional public void excluir(Long id){repositorio.delete(bloquear(id));}
    @Transactional public Produto movimentar(Long id, int quantidade, boolean entrada){
        if(quantidade<=0) throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Quantidade deve ser positiva");
        Produto p=bloquear(id);
        long saldo=(long)p.getQuantidade()+(entrada ? quantidade : -quantidade);
        if(saldo<0) throw new ResponseStatusException(HttpStatus.CONFLICT,"Estoque insuficiente");
        if(saldo>Integer.MAX_VALUE) throw new ResponseStatusException(HttpStatus.CONFLICT,"Limite de estoque excedido");
        p.setQuantidade((int)saldo); return repositorio.save(p);
    }
    public List<Produto> alertas(){return listar().stream().filter(p->!p.getStatusEstoque().equals("ADEQUADO")).toList();}
    public ResumoEstoqueDTO resumo(){
        List<Produto> produtos=listar();
        long unidades=0, baixos=0, esgotados=0;
        BigDecimal total=BigDecimal.ZERO.setScale(2);
        for(Produto p:produtos){
            unidades+=p.getQuantidade();
            total=total.add(p.getPreco().multiply(BigDecimal.valueOf(p.getQuantidade())));
            if(p.getQuantidade()==0) esgotados++;
            else if(p.getQuantidade()<=p.getEstoqueMinimo()) baixos++;
        }
        return new ResumoEstoqueDTO(produtos.size(),unidades,baixos,esgotados,total);
    }
}
