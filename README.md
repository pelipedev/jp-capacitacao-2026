# CAPACITAÇÃO JOVENS PROFISSIONAIS E 40+ ORACLE JAVA

# <img title="" src="https://dca.cat/wp-content/uploads/2025/06/AF_MINSAIT_LOG_RGB_POS-scaled.png" alt="Minsait Cyber - DCA" width="336" data-align="inline"><img title="" src="https://ozvid.com/image/files/java_Ozvid.png" alt="Professional Java App Development | OZVID Technologies" width="278" data-align="inline">

Esse é um projeto de conclusão de curso de capacitação da Minsait em Java, do programa Jovens Profissionais e 40+.

[Repositório do projeto base · GitHub](https://github.com/Felipe-Abreu/jp-capacitacao-2026)

- Tópicos abordados na capacitação
  
  - Fundamentos Java
  
  - Banco de Dados Oracle
  
  - Configuração de ambiente para uso de IDEs e programação em Java
  
  - Gestão de Projetos Ágeis
  
  - Java Web

<details>
<summary>⛾ O que foi implementado?</summary>
 
1. **Categorias e Organização do Catálogo**
   
   **Regras**:
   
   - Todo produto deve pertencer a uma categoria.
   - Categorias podem ter hierarquia (pai → filho).
   - Nome de categoria deve ser único no mesmo nível.
   
   Validação nome obrigatório (**nullable = false**) e duplicidade proibida (**unique = true**)

2. **Controle de Estoque (Inventário)**
   
   **Regras**:
   
   - Cada ajuste de estoque gera um registro de `InventoryTransaction`.
   - A venda/pedido deve diminuir o estoque.
   - Impedir vendas com estoque insuficiente.
   - Notificar quando um produto atingir estoque mínimo (pode ser apenas flag).
   
   **Tipos de transação:**
   
   - Entrada (compra/fornecedor)
   - Saída (venda)
   - Ajuste
   - Devolução
   
   **Tarefas**
   
   - Criar entidade Categoria.
   - Associar Produto → Categoria.
   - Implementar busca de produtos por nome/categoria.
   - Validar dados básicos (preço > 0, nome obrigatório).
   - Controlar estoque com `InventoryTransaction` (**TransacaoEstoque**)
   
   Logging feito com **SLF4J**
   Testes dos endpoints realizados no Swagger, API funcionando
   Criado, no banco de dados local, usuário "jp_capacitacao" para acesso ao banco de dados.

</details>

<details>
<summary>⛾ Glossário</summary>

Esse programa utiliza diversos recursos padrões da indústria, sendo esses alguns dos principais do repositório, os quais foram demonstrados na capacitação.

- API REST
  
  - API REST define uma **interface** consistente para interações entre clientes e servidores. É uma API (**A**pplication **P**rogramming **I**nterface) em conformidade com os princípios do estilo arquitetônico REST (**Re**presentational **S**tate **T**ransfer). As principais vantagens de uma API RESTful são a arquitetura otimizada para lidar com grande volume de requisições, a sua alta flexibilidade, e a padronização presente. Além disso, dependendo do jeito que é implementado, pode possuir muita segurança.

- Spring Boot
  
  - É uma extensão do Spring Framework, que busca simplificar o processo de desenvolvimento e configuração de projetos em Java. O Spring Boot ajuda drasticamente no desenvolvimento de aplicações web e microsserviços, principalmente com a injeção de dependências, e a inversão de controle - a arquitetura do programa é decidida pelo Spring Framework, facilitando o desenvolvimento do programa.

- Lombok
  
  - O Lombok é apenas uma biblioteca Java, que torna a experiência de programação em Java menos maçantes através de anotações (@). Os métodos mais usados em Java que costumam tomar múltiplas linhas de código tomam apenas uma linha - para definir métodos Get e Set, basta adicionar "@Getter" e "@Setter" no código, por exemplo.

- MVCS
  
  - É um padrão arquitetural de software, que divide o código em partes menores, tornando: Model, View, Controller e Service.
    
    **Model**: Representa as entidades, tabelas e a estrutura de dados que interagem diretamente com o banco de dados
    
    **View**: Define como os dados são formatados e apresentados para o cliente ao final do request
    
    **Controller**: Funciona como a porta de entrada da API, é um intermediário, responsável por receber os métodos HTTP do cliente (HTTP Request)
    
    **Service**: Onde ocorre o processamento da aplicação - a lógica de negócio, os cálculos e as regras do sistema estão isoladas nessa parte.

- CRUD
  
  - Significa *Create, Read, Update, Delete* (Criar, Ler, Atualizar e Deletar). Representa as **quatro operações fundamentais** que um sistema realiza em um banco de dados, interagem diretamente com os métodos HTTP da API REST.

- Swagger (OpenAPI)
  
  - Uma ferramenta que lê automaticamente as anotações do código e gera uma página web de documentação, pode até ser considerada uma front-end. Permite que os usuários testem os endpoints, vejam os parâmetros necessários e simulem as requisições direto pelo navegador.

- JPA / Hibernate
  
  - JPA (Java Persistence API) é uma **especificação** usada para criar versões orientadas a objetos de entidades relacionais - JPA é a interface, e Hibernate é uma implementação dessa especificação, responsável pela execução, seguindo essas regras. Usando as anotações (@) do JPA, o Hibernate "gera" os argumentos em SQL (INSERT, SELECT etc...)

</details>


**Agradeço aos orientadores que nos auxiliaram durante essas 6 semanas - Felipe Abreu, Leonardo Mattos, Carlos Aguiar e Matheus Ycaro**


