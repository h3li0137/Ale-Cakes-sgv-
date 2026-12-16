# SGV — Sistema Gerenciador de Vendas

Sistema web de gerenciamento de vendas desenvolvido em Java com Spring Boot, a partir do projeto-exemplo da disciplina de Programação Orientada a Objetos.

> **Projeto de estudos e portfólio.** Não é um sistema em produção: o objetivo é praticar e demonstrar conceitos de desenvolvimento web com Java, Spring e banco de dados relacional.

## Funcionalidades

- Login com Spring Security (senhas com hash BCrypt) e autorização por papel (`ADMIN` para a área de usuários)
- Cadastro e gerenciamento de produtos
- Cadastro de clientes pessoa física e pessoa jurídica
- Registro e gerenciamento de vendas e itens
- Descontos aplicáveis às vendas
- Gerenciamento de usuários do sistema (área restrita a administradores)

## Tecnologias

- Java 17
- Spring Boot 3.0.6 (Web, Data JPA, Security, Thymeleaf e Validation)
- Maven (com wrapper incluído no projeto)
- Banco de dados H2 (ambiente de desenvolvimento)
- Lombok

## Estrutura do projeto

```
src/main/java/br/com/sgv/
├── controller/   # Controllers MVC (produtos, vendas, usuários, login...)
├── model/        # Entidades JPA (Produto, Venda, Pessoa, Usuario...)
├── repository/   # Repositórios Spring Data JPA
├── SecurityConfig.java           # Regras de acesso e login
└── CustomUserDetailService.java  # Autenticação a partir do banco
src/main/resources/
├── templates/    # Páginas Thymeleaf
└── application.properties  # Configuração via variáveis de ambiente
```

## Arquitetura

![Diagrama da arquitetura do SGV](docs/arquitetura.svg)

*Diagrama da arquitetura (não é uma captura de tela): fluxo MVC do Spring Boot, com templates Thymeleaf, segurança e persistência via Spring Data JPA no banco H2 de desenvolvimento.*

## Pré-requisitos

- JDK 17 instalado
- Git (opcional, para clonar o repositório)

Não é necessário instalar o Maven separadamente: o projeto inclui o Maven Wrapper (`mvnw`).

## Como executar

```bash
git clone https://github.com/h3li0137/Ale-Cakes-sgv-.git
cd Ale-Cakes-sgv-
./mvnw spring-boot:run
```

No Windows, use `mvnw.cmd spring-boot:run`.

Com a aplicação no ar, acesse <http://localhost:8080/> (porta padrão de desenvolvimento; veja as variáveis abaixo para mudar).

Na primeira execução, o H2 cria o banco local e as tabelas. Para conseguir logar, crie um usuário administrador no seu banco local seguindo o modelo em [`src/main/resources/sql/user.sql`](src/main/resources/sql/user.sql) — o hash BCrypt da senha é gerado por você, no seu ambiente.

## Configuração e segurança

Nenhum segredo fica versionado neste repositório: senhas, chaves e certificados são configuração local de cada ambiente, lida de variáveis de ambiente. O arquivo [`.env.example`](.env.example) lista os nomes esperados (sem valores reais), e o `.gitignore` ignora `.env`, keystores (`*.jks`, `*.p12`) e bancos locais (`*.mv.db`).

| Variável | Padrão local | Para que serve |
| --- | --- | --- |
| `DB_URL` | `jdbc:h2:~/db` | URL JDBC do banco H2 |
| `DB_USERNAME` | `sgv` | Usuário do banco local |
| `DB_PASSWORD` | *(vazio)* | Senha do banco local — defina a sua |
| `SERVER_PORT` | `8080` | Porta HTTP da aplicação |
| `SHOW_SQL` | `false` | Log de SQL do Hibernate (só para depurar) |
| `H2_CONSOLE_ENABLED` | `false` | Console web do H2 (uso local; exige login `ADMIN`) |
| `DDL_AUTO` | `update` | Estratégia de schema do Hibernate (estudos) |
| `SSL_ENABLED` | `false` | Liga HTTPS com keystore próprio |
| `SSL_KEY_STORE` | *(vazio)* | Caminho do seu keystore PKCS12 |
| `SSL_KEY_STORE_PASSWORD` | *(vazio)* | Senha do seu keystore |
| `SSL_KEY_ALIAS` | `tomcat` | Alias da chave no keystore |

Notas práticas:

- Se você já tinha um banco local criado com outra senha, informe essa senha em `DB_PASSWORD` ou apague o arquivo local do banco para começar do zero.
- HTTPS é opcional para estudo: gere seu próprio keystore, defina `SSL_ENABLED=true` (e, se quiser, `SERVER_PORT=8443`) e acesse `https://localhost:8443/`. Com SSL ligado, a aplicação passa a exigir conexão segura.
- O console do H2 vem desligado. Para inspecionar o banco localmente, suba com `H2_CONSOLE_ENABLED=true` e acesse `/h2-console` logado como `ADMIN`.

Exemplo (Linux/macOS):

```bash
DB_PASSWORD='sua-senha-local' ./mvnw spring-boot:run
```

## Aprendizados

- Modelagem orientada a objetos e mapeamento objeto-relacional com JPA/Hibernate
- Arquitetura MVC com Spring MVC e templates Thymeleaf
- Autenticação e autorização com Spring Security (form login, BCrypt, papéis)
- Repositórios com Spring Data JPA e validação de formulários
- Boas práticas de configuração: segredos fora do código, via variáveis de ambiente, e `.gitignore` para chaves e bancos locais

## Próximos passos

- [ ] Renomear o repositório removendo o hífen final do nome e adicionar descrição e tópicos no GitHub
- [ ] Adicionar prints de tela das principais páginas neste README
- [ ] Escrever testes automatizados (unitários e de integração) além do teste de contexto
- [ ] Atualizar o Spring Boot para uma versão mais recente
- [ ] Avaliar migrations versionadas (Flyway) no lugar do `ddl-auto=update`
- [ ] Revisar o histórico antigo do Git: credenciais que já foram commitadas no passado devem ser consideradas expostas e trocadas, mesmo após removidas da versão atual

## Origem do projeto

Baseado no sistema-exemplo utilizado nas aulas de Programação Orientada a Objetos em Java, adaptado durante os estudos.

## Autor

Helio — estudante de Análise e Desenvolvimento de Sistemas (ADS), em busca de oportunidades júnior em tecnologia.
