# SGV — Sistema Gerenciador de Vendas

Sistema web de gerenciamento de vendas desenvolvido em Java com Spring Boot, a partir do projeto-exemplo da disciplina de Programação Orientada a Objetos. O repositório é mantido para fins de estudo e portfólio.

## Tecnologias

- Java 17
- Spring Boot 3.0.6 (Web, Data JPA, Security, Thymeleaf e Validation)
- Maven (com wrapper incluído no projeto)
- Banco de dados H2 (ambiente de desenvolvimento)
- Lombok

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

Com a aplicação no ar, acesse o endereço local configurado no projeto (por padrão, `https://localhost:8443/`).

## Configuração e segurança

- Credenciais de acesso, chaves e certificados são configuração local de cada ambiente: **não devem ser commitados** no repositório.
- O `.gitignore` do projeto ignora arquivos de keystore (`*.jks`, `*.p12`), bancos locais (`*.mv.db`) e arquivos `.env`.
- Para rodar localmente, gere suas próprias chaves e configure os usuários iniciais no seu ambiente de desenvolvimento.

## Origem do projeto

Baseado no sistema-exemplo utilizado nas aulas de Programação Orientada a Objetos em Java, adaptado durante os estudos.

## Autor

Helio — estudante de Análise e Desenvolvimento de Sistemas (ADS), em busca de oportunidades júnior em tecnologia.
