# Stock Fácil — Sistema de Gerenciamento de Estoque

## Sobre o projeto

O Stock Fácil é um sistema de gerenciamento de estoque desenvolvido como projeto acadêmico do curso de Análise e Desenvolvimento de Sistemas (ADS).

A aplicação consiste em uma API REST destinada ao gerenciamento de produtos e ao acompanhamento do estoque de pequenos estabelecimentos comerciais.

O projeto prioriza simplicidade, funcionalidade, organização do código e qualidade de software.

## Objetivos

- Desenvolver uma aplicação back-end utilizando Java e Spring Boot.
- Implementar operações completas de CRUD.
- Realizar a persistência de informações em banco de dados.
- Aplicar regras de negócio para controle de estoque.
- Implementar testes automatizados.
- Documentar os recursos da API utilizando Swagger.

## Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 21 | Linguagem de programação |
| Spring Boot | Desenvolvimento back-end |
| Spring Data JPA | Persistência de dados |
| Hibernate | Mapeamento objeto-relacional |
| H2 Database | Banco de dados local |
| Swagger / OpenAPI | Documentação da API |
| Maven | Gerenciamento de dependências |
| JUnit 5 | Testes automatizados |
| Mockito | Testes unitários |
| JaCoCo | Cobertura de código |
| VS Code | Ambiente de desenvolvimento |
| Git e GitHub | Versionamento e distribuição |

## Funcionalidades

- Cadastro de produtos.
- Consulta de produtos.
- Atualização de produtos.
- Exclusão de produtos.
- Entrada e saída de mercadorias.
- Validação de informações.
- Bloqueio de estoque negativo.
- Alertas de estoque baixo.
- Identificação de produtos esgotados.
- Cálculo do valor total do estoque.
- Resumo geral do estoque.

## Diferencial do projeto

O sistema realiza a classificação automática dos produtos conforme a quantidade disponível e o estoque mínimo definido.

- **Estoque adequado:** quantidade superior ao estoque mínimo.
- **Estoque baixo:** quantidade positiva igual ou inferior ao estoque mínimo.
- **Esgotado:** quantidade igual a zero.

Essa funcionalidade auxilia na identificação de produtos que necessitam de reposição.

## Arquitetura

O projeto utiliza uma arquitetura em camadas:

- Controller: gerenciamento das requisições HTTP.
- Service: implementação das regras de negócio.
- Repository: comunicação com o banco de dados.
- Model: representação das entidades.
- DTO: transferência e validação de dados.
- Exception: tratamento de erros.

## Pré-requisitos

- Java JDK 21.
- Apache Maven 3.9 ou superior compatível.
- Conexão com a internet na primeira execução para baixar as dependências.

## Como executar

1. Baixe ou clone o repositório.
2. Abra a pasta que contém o arquivo pom.xml no VS Code.
3. Abra o terminal integrado.
4. Execute `mvn clean compile`.
5. Execute `mvn spring-boot:run`.
6. Acesse o Swagger pelo navegador.

## Endereços da aplicação

| Recurso | Endereço |
|---|---|
| Swagger | http://localhost:8080/swagger-ui/index.html |
| API de produtos | http://localhost:8080/produtos |
| Console H2 | http://localhost:8080/h2-console |

## Endpoints da API

| Método | Endpoint | Descrição |
|---|---|---|
| POST | /produtos | Cadastrar produto |
| GET | /produtos | Listar produtos |
| GET | /produtos/{id} | Consultar produto |
| PUT | /produtos/{id} | Atualizar produto |
| DELETE | /produtos/{id} | Excluir produto |
| PATCH | /produtos/{id}/entrada | Registrar entrada |
| PATCH | /produtos/{id}/saida | Registrar saída |
| GET | /estoque/alertas | Consultar alertas |
| GET | /estoque/resumo | Consultar resumo |

## Banco de dados

O projeto utiliza o banco de dados H2 com persistência local.

A tabela de produtos é criada automaticamente pelo Spring Data JPA.

Configurações do console:

- Driver: org.h2.Driver
- JDBC URL: jdbc:h2:file:./dados/estoque
- Usuário: sa
- Senha: deixar em branco

Os dados são armazenados localmente na pasta dados, criada automaticamente durante a execução.

## Testes automatizados

Para executar os testes, utilize:

`mvn test`

Para executar os testes e gerar o relatório de cobertura, utilize:

`mvn clean verify`

O relatório JaCoCo estará disponível em:

`target/site/jacoco/index.html`

## Resultados de cobertura

Resultados registrados durante a validação do projeto:

| Indicador | Resultado |
|---|---:|
| Cobertura de instruções | 97% |
| Cobertura de ramificações | 95% |
| Cobertura de linhas | 98,36% |
| Cobertura de métodos | 95,65% |
| Classes exercitadas | 100% |

Os testes abrangem operações de gerenciamento de produtos, validações, movimentações de estoque e regras de negócio.

## Evidências

A pasta evidencias destina-se ao armazenamento das capturas de tela da aplicação, do banco de dados, dos testes automatizados e do relatório de cobertura.

## Considerações finais

O Stock Fácil foi desenvolvido com foco na aplicação prática dos conhecimentos de programação back-end, orientação a objetos, persistência de dados, serviços REST e qualidade de software.

A aplicação é destinada ao uso acadêmico e à execução local. Não possui autenticação ou interface gráfica própria e não deve ser exposta diretamente à internet.

## Informações do projeto

- Curso: Análise e Desenvolvimento de Sistemas.
- Projeto: Sistema de Gerenciamento de Estoque.
- Versão: 1.0.0.
- Finalidade: Acadêmica.
- Ano: 2026.