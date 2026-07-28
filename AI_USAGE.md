# AI Usage

## Política de Uso de IA

Este projeto utilizou Inteligência Artificial como ferramenta de apoio ao desenvolvimento (AI as a Co-Pilot), mantendo toda a responsabilidade técnica sobre o código implementado.

Todas as soluções sugeridas foram analisadas, adaptadas, testadas e corrigidas antes de serem incorporadas ao projeto.

---

# Ferramentas utilizadas

- ChatGPT (OpenAI)

---

# Prompts estratégicos utilizados

A IA foi utilizada principalmente para acelerar tarefas repetitivas e apoiar decisões arquiteturais.

Exemplos:

- criação do projeto Spring Boot
- organização da arquitetura em camadas
- geração de DTOs
- criação das entidades JPA
- implementação do Repository utilizando Spring Data JPA
- implementação do Mapper
- geração inicial da Service
- criação do Controller REST
- criação das migrations Flyway
- configuração do Docker Compose
- configuração do PostgreSQL
- tratamento global de exceções
- organização do projeto em pacotes
- sugestões de boas práticas de arquitetura

---

# Problemas encontrados nas respostas da IA

Durante o desenvolvimento algumas respostas precisaram ser corrigidas manualmente.

## 1. Estrutura duplicada da Service

Inicialmente foi gerada uma implementação incorreta contendo duas classes de serviço:

```
service/CreditService.java
service/CreditServiceImpl.java
service/impl/CreditServiceImpl.java
```

Foi necessário remover a implementação duplicada e manter apenas:

```
service/CreditService.java
service/impl/CreditServiceImpl.java
```

---

## 2. Imports ausentes

Em alguns momentos a IA omitiu imports necessários, como:

```
java.util.UUID
```

A ausência desses imports gerou erros de compilação que foram corrigidos manualmente.

---

## 3. Configuração do Docker

Durante a configuração inicial do Docker Desktop ocorreram problemas relacionados ao WSL2.

Foi necessário:

- instalar o WSL
- reiniciar o Windows
- validar o Docker Engine
- verificar o Docker Compose

Essas etapas dependeram de configuração manual do ambiente e não apenas das respostas da IA.

---

## 4. Compatibilidade com Spring Boot 4

Algumas sugestões iniciais consideravam comportamentos comuns do Spring Boot 3.

Foi necessário adaptar a implementação para o Spring Boot 4 utilizado no projeto.

---

# Análise crítica

## Onde a IA economizou tempo

- geração de código repetitivo
- estruturação das classes
- criação dos DTOs
- configuração inicial do projeto
- organização em camadas
- implementação do Mapper
- implementação do tratamento global de exceções
- definição da arquitetura

---

## Onde a IA exigiu validação

- configuração do ambiente Docker
- compatibilidade entre versões do Spring Boot
- organização dos pacotes
- correção de imports
- resolução de erros de compilação
- ajustes na estrutura das Services

---

# Considerações finais

A IA foi utilizada como ferramenta de produtividade e apoio ao desenvolvimento, mas todas as decisões técnicas permaneceram sob responsabilidade da autora.

Cada sugestão foi revisada, compilada e validada por meio de testes locais, execução da aplicação e verificação dos resultados no PostgreSQL e no Swagger.