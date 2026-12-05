package com.stockfacil;
import com.stockfacil.repository.ProdutoRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest
@AutoConfigureMockMvc
class ProdutoApiTest {
    @Autowired MockMvc mvc;
    @Autowired ProdutoRepository repositorio;
    @Autowired ObjectMapper json;
    static final String DADOS="""
        {"nome":"Mouse","preco":35.00,"quantidade":10,"estoqueMinimo":5}
        """;
    @BeforeEach void limpar(){repositorio.deleteAll();}
    long cadastrar() throws Exception {
        String resposta=mvc.perform(post("/produtos").contentType("application/json").content(DADOS)).andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        return json.readTree(resposta).get("id").asLong();
    }
    @Test void crud() throws Exception {
        long id=cadastrar();
        mvc.perform(get("/produtos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].nome").value("Mouse"));
        mvc.perform(get("/produtos/{id}",id)).andExpect(status().isOk());
        mvc.perform(put("/produtos/{id}",id).contentType("application/json").content(DADOS.replace("Mouse","Teclado"))).andExpect(status().isOk()).andExpect(jsonPath("$.nome").value("Teclado"));
        mvc.perform(delete("/produtos/{id}",id)).andExpect(status().isNoContent());
        mvc.perform(get("/produtos/{id}",id)).andExpect(status().isNotFound());
    }
    @Test void validacao() throws Exception {
        for(String dados: new String[]{DADOS.replace("Mouse",""),DADOS.replace("35.00","-1"),DADOS.replace(":10",":-1"),DADOS.replace(":5",":-1"),"{}"})
            mvc.perform(post("/produtos").contentType("application/json").content(dados)).andExpect(status().isBadRequest());
    }
    @Test void movimentacaoEAlertas() throws Exception {
        long id=cadastrar();
        mvc.perform(patch("/produtos/{id}/entrada",id).contentType("application/json").content("{\"quantidade\":2}")).andExpect(status().isOk()).andExpect(jsonPath("$.quantidade").value(12));
        mvc.perform(patch("/produtos/{id}/saida",id).contentType("application/json").content("{\"quantidade\":7}")).andExpect(status().isOk()).andExpect(jsonPath("$.statusEstoque").value("ESTOQUE_BAIXO"));
        mvc.perform(get("/estoque/alertas")).andExpect(status().isOk()).andExpect(jsonPath("$[0].id").value((int)id));
        mvc.perform(get("/estoque/resumo")).andExpect(status().isOk()).andExpect(jsonPath("$.valorTotal").value(175.0));
        mvc.perform(patch("/produtos/{id}/saida",id).contentType("application/json").content("{\"quantidade\":6}")).andExpect(status().isConflict());
        mvc.perform(patch("/produtos/{id}/saida",id).contentType("application/json").content("{\"quantidade\":5}")).andExpect(status().isOk()).andExpect(jsonPath("$.statusEstoque").value("ESGOTADO"));
        mvc.perform(patch("/produtos/{id}/entrada",id).contentType("application/json").content("{\"quantidade\":0}")).andExpect(status().isBadRequest());
    }
    @Test void swagger() throws Exception {mvc.perform(get("/v3/api-docs")).andExpect(status().isOk());}
}
