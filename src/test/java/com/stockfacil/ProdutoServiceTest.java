package com.stockfacil;
import com.stockfacil.dto.*;
import com.stockfacil.model.Produto;
import com.stockfacil.repository.ProdutoRepository;
import com.stockfacil.service.ProdutoService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class ProdutoServiceTest {
    @Mock ProdutoRepository repositorio;
    @InjectMocks ProdutoService servico;
    Produto produto(int q){return new Produto(new ProdutoDTO("Mouse",null,null,new BigDecimal("35.00"),q,5));}
    @Test void entrada(){Produto p=produto(10); when(repositorio.buscarParaAlteracao(1L)).thenReturn(Optional.of(p)); when(repositorio.save(p)).thenReturn(p); assertEquals(13,servico.movimentar(1L,3,true).getQuantidade());}
    @Test void saida(){Produto p=produto(10); when(repositorio.buscarParaAlteracao(1L)).thenReturn(Optional.of(p)); when(repositorio.save(p)).thenReturn(p); assertEquals(7,servico.movimentar(1L,3,false).getQuantidade());}
    @Test void saldoInsuficiente(){Produto p=produto(2); when(repositorio.buscarParaAlteracao(1L)).thenReturn(Optional.of(p)); assertEquals(409,assertThrows(ResponseStatusException.class,()->servico.movimentar(1L,3,false)).getStatusCode().value()); assertEquals(2,p.getQuantidade()); verify(repositorio,never()).save(any());}
    @Test void quantidadeInvalida(){assertEquals(400,assertThrows(ResponseStatusException.class,()->servico.movimentar(1L,0,true)).getStatusCode().value());}
    @Test void limiteInteiro(){when(repositorio.buscarParaAlteracao(1L)).thenReturn(Optional.of(produto(Integer.MAX_VALUE))); assertEquals(409,assertThrows(ResponseStatusException.class,()->servico.movimentar(1L,1,true)).getStatusCode().value());}
    @Test void resumo(){when(repositorio.findAll(Sort.by("id"))).thenReturn(List.of(produto(10),produto(5),produto(0))); var r=servico.resumo(); assertEquals(3,r.produtosCadastrados()); assertEquals(15,r.unidadesEmEstoque()); assertEquals(1,r.produtosComEstoqueBaixo()); assertEquals(1,r.produtosEsgotados()); assertEquals(new BigDecimal("525.00"),r.valorTotal());}
    @Test void alertas(){when(repositorio.findAll(Sort.by("id"))).thenReturn(List.of(produto(10),produto(5),produto(0))); assertEquals(2,servico.alertas().size());}
    @Test void inexistente(){when(repositorio.findById(1L)).thenReturn(Optional.empty()); assertEquals(404,assertThrows(ResponseStatusException.class,()->servico.consultar(1L)).getStatusCode().value());}
}
