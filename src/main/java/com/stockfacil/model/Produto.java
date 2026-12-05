package com.stockfacil.model;
import com.stockfacil.dto.ProdutoDTO;
import jakarta.persistence.*;
import java.math.BigDecimal;
@Entity
@Table(name="produtos")
public class Produto {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false,length=120) private String nome;
    @Column(length=500) private String descricao;
    @Column(length=100) private String categoria;
    @Column(nullable=false,precision=14,scale=2) private BigDecimal preco;
    @Column(nullable=false) private Integer quantidade;
    @Column(nullable=false) private Integer estoqueMinimo;
    protected Produto() {}
    public Produto(ProdutoDTO dados) { atualizar(dados); }
    public void atualizar(ProdutoDTO dados) {
        nome=dados.nome(); descricao=dados.descricao(); categoria=dados.categoria();
        preco=dados.preco(); quantidade=dados.quantidade(); estoqueMinimo=dados.estoqueMinimo();
    }
    public Long getId(){return id;}
    public String getNome(){return nome;}
    public String getDescricao(){return descricao;}
    public String getCategoria(){return categoria;}
    public BigDecimal getPreco(){return preco;}
    public Integer getQuantidade(){return quantidade;}
    public Integer getEstoqueMinimo(){return estoqueMinimo;}
    public void setQuantidade(Integer quantidade){this.quantidade=quantidade;}
    // Esgotado tem prioridade sobre estoque baixo.
    public String getStatusEstoque(){
        if(quantidade==0) return "ESGOTADO";
        return quantidade<=estoqueMinimo ? "ESTOQUE_BAIXO" : "ADEQUADO";
    }
}
