# Sistema de Gerenciamento de Currículos e Vagas

## 📋 Descrição da Solução

Este projeto é uma **solução completa de sistema de envio de currículos para vagas** que automatiza o processo de recrutamento e seleção através da **determinação automática da compatibilidade entre o currículo do usuário e as vagas disponíveis**. A solução foi desenvolvida para **diminuir significativamente o trabalho repetitivo dos funcionários de RH**, permitindo que eles foquem em atividades estratégicas enquanto o sistema realiza a triagem inicial e análise de compatibilidade de forma automatizada.

### 🎯 Objetivo Principal

O sistema utiliza **Inteligência Artificial** para analisar automaticamente a compatibilidade entre os perfis dos candidatos e as vagas de emprego, gerando pontuações de match que auxiliam os profissionais de RH na tomada de decisão. Quando um candidato se aplica para uma vaga, o sistema envia os dados do currículo para um serviço de análise de IA que processa a compatibilidade e retorna informações detalhadas sobre o alinhamento entre o perfil do candidato e os requisitos da vaga.

### 🏗️ Arquitetura e Tecnologias

A solução foi construída com uma arquitetura moderna e escalável, utilizando as seguintes tecnologias e práticas:

#### **Backend Java com Spring Framework**
- **Java 21**: Utilizando as mais recentes features da linguagem para garantir performance e modernidade
- **Spring Boot 3.5.7**: Framework principal que fornece automação de configuração e desenvolvimento rápido
- **Spring Security**: Implementação robusta de segurança com autenticação baseada em tokens JWT
- **Spring Data JPA**: Camada de abstração para acesso a dados, facilitando operações com o banco de dados
- **Gradle**: Ferramenta de build moderna e eficiente para gerenciamento de dependências

#### **Segurança com Spring Security e JWT**
- **Autenticação JWT (JSON Web Token)**: Sistema de autenticação stateless que permite segurança escalável
- **Spring Security Filter Chain**: Filtros personalizados para validação de tokens em cada requisição
- **Controle de Acesso Baseado em Roles (RBAC)**: Diferenciação de permissões entre candidatos e administradores (RH)
- **Tratamento de Exceções de Segurança**: Handlers customizados para tokens expirados, inválidos e acesso negado
- **Criptografia de Senhas**: Utilização do BCrypt para hash seguro de senhas dos usuários

#### **Mensageria com Apache Kafka**
- **Spring Kafka**: Integração nativa com Kafka para produção de eventos
- **Arquitetura Assíncrona**: Desacoplamento entre o sistema principal e o processamento de análise de compatibilidade
- **Tolerância a Falhas**: Configuração de retries e acks para garantir entrega confiável das mensagens
- **Serialização JSON**: Uso de JsonSerializer para comunicação estruturada entre serviços
- **Tópico de Eventos**: Tópico `applications-submitted` para receber todas as candidaturas

#### **Banco de Dados em Cloud Azure**
- **Microsoft SQL Server**: Banco de dados relacional hospedado na nuvem Azure
- **Azure SQL Database**: Infraestrutura gerenciada na cloud para alta disponibilidade e escalabilidade
- **Spring Data JPA com Hibernate**: ORM para mapeamento objeto-relacional
- **Dialeto SQL Server**: Configuração otimizada para SQL Server com suporte a tipos JSON nativos
- **Conexão Segura**: Configuração de credenciais via variáveis de ambiente para segurança

#### **Pipelines CI/CD na Azure**
- **Azure DevOps Pipelines**: Automação completa do processo de build, teste e deploy
- **Integração Contínua**: Execução automática de testes unitários e de integração a cada commit
- **Deploy Automatizado**: Implantação automática em ambientes de desenvolvimento, staging e produção
- **Containerização**: Suporte a Docker para deploy consistente em diferentes ambientes
- **Qualidade de Código**: Validação automática de código e cobertura de testes

### 🔄 Fluxo de Funcionamento

1. **Cadastro e Autenticação**: Candidatos e profissionais de RH se registram no sistema e recebem tokens JWT para autenticação
2. **Gestão de Perfis**: Candidatos cadastram seus currículos completos com informações detalhadas (experiência, habilidades, formação, etc.)
3. **Publicação de Vagas**: Profissionais de RH cadastram vagas com requisitos e descrições detalhadas
4. **Aplicação em Vagas**: Candidatos se aplicam para vagas de interesse
5. **Evento no Kafka**: Ao se candidatar, o sistema envia um evento assíncrono para o Kafka contendo os dados do currículo
6. **Análise de Compatibilidade**: Um serviço externo (desenvolvido em C#) consome o evento do Kafka e utiliza IA para analisar a compatibilidade
7. **Resultado para RH**: O sistema de IA retorna uma pontuação de compatibilidade que auxilia o RH na triagem inicial

### 🛡️ Segurança e Boas Práticas

- **Autenticação JWT Stateless**: Tokens com expiração configurável para segurança
- **Validação de Tokens**: Filtro personalizado que valida cada requisição antes de permitir acesso
- **Controle de Acesso Granular**: Endpoints protegidos por roles (ADMIN para RH, USER para candidatos)
- **Tratamento de Exceções**: Handlers customizados para diferentes tipos de erros de autenticação e autorização
- **Variáveis de Ambiente**: Credenciais sensíveis armazenadas de forma segura
- **Conexões Seguras**: Comunicação criptografada com banco de dados e serviços externos

### 📊 Benefícios da Solução

- **Redução de Trabalho Repetitivo**: Automatização da triagem inicial de currículos
- **Escalabilidade**: Arquitetura preparada para lidar com grandes volumes de candidaturas
- **Confiabilidade**: Mensageria assíncrona garante que nenhuma candidatura seja perdida
- **Desacoplamento**: Análise de IA processada de forma independente do sistema principal
- **Segurança**: Implementação robusta de autenticação e autorização
- **Monitoramento**: Ferramentas para acompanhamento de eventos e métricas do sistema

---

Este projeto é um sistema completo para cadastro de currículos e gestão de vagas, voltado tanto para candidatos quanto para RH, com autenticação JWT e integração avançada com Kafka para eventos de candidatura.

## Descrição

- **Candidatos** podem criar conta, autenticar-se via JWT, cadastrar, editar, visualizar e deletar o próprio currículo (CRUD completo).
- **RH** pode cadastrar vagas de emprego.
- **Candidatos** podem se aplicar para vagas disponíveis.
- Ao se candidatar, um evento é enviado para o **Kafka**, permitindo integração com outros sistemas ou processamento assíncrono.

## Funcionalidades

- Autenticação JWT
- Cadastro/Login de usuários
- CRUD de Currículos
- Cadastro de Vagas (Restrito ao RH)
- Aplicação em vagas (candidato se inscreve)
- Envio de eventos para o Kafka a cada candidatura

## 🛠️ Tecnologias Utilizadas

### Backend e Framework
- **Java 21**: Linguagem de programação com suporte a features modernas
- **Spring Boot 3.5.7**: Framework principal para desenvolvimento de aplicações Java
- **Spring Security**: Framework de segurança para autenticação e autorização
- **Spring Data JPA**: Abstração para acesso a dados com Hibernate
- **Gradle**: Ferramenta de build e gerenciamento de dependências

### Segurança
- **JWT (JSON Web Token)**: Autenticação stateless com tokens seguros
- **Spring Security Filter Chain**: Filtros personalizados para validação de tokens
- **BCrypt**: Criptografia de senhas
- **Auth0 JWT Library**: Biblioteca para geração e validação de tokens JWT

### Banco de Dados
- **Microsoft SQL Server**: Banco de dados relacional
- **Azure SQL Database**: Instância hospedada na nuvem Azure com alta disponibilidade
- **Hibernate**: ORM (Object-Relational Mapping) para mapeamento de entidades
- **Spring Data JPA**: Camada de abstração para operações de banco de dados

### Mensageria
- **Apache Kafka**: Plataforma de streaming de eventos distribuída
- **Spring Kafka**: Integração do Spring Framework com Kafka
- **Kafka UI**: Interface web para monitoramento de tópicos e mensagens

### DevOps e Cloud
- **Azure DevOps**: Plataforma para CI/CD e gerenciamento de projetos
- **Azure Pipelines**: Pipelines de integração e entrega contínua
- **Docker**: Containerização da aplicação
- **Docker Compose**: Orquestração de containers para serviços dependentes

### Integração e Automação
- **n8n**: Plataforma de automação de workflows
- **C#**: Aplicação consumidora de eventos Kafka para análise de IA

### Testes
- **JUnit 5**: Framework de testes unitários
- **Spring Boot Test**: Suporte a testes de integração
- **Spring Security Test**: Testes de segurança e autenticação

## Como executar

### Pré-requisitos

- Docker e Docker Compose instalados (se desejar rodar tudo em containers)
- Java 21
- Gradle (opcional, pois já está configurado para uso com wrapper)

### Subindo os serviços dependentes (Kafka)

Entre na pasta `docker` e execute:
```bash
docker-compose up -d
```

### Configuração do banco e Kafka

Configure as variáveis de ambiente no `application.properties`:
- `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`
- O banco de dados está hospedado na Azure (cloud)
- O Kafka já está configurado para se conectar ao broker externo especificado.

### Build e execução

Para rodar localmente:
```bash
./gradlew build
java -jar build/libs/globalsolution-0.0.1-SNAPSHOT.jar
```

Ou utilizando o Dockerfile já pronto:
```bash
docker build -t globalsolution-empregos .
docker run -p 8080:8080 globalsolution-empregos
```

## Endpoints Principais

- `POST /auth/register` — Criação de usuário
- `POST /auth/login` — Login (retorna JWT)
- `POST /candidate/profile` — CRUD do currículo
- `GET /jobs` — Listagem de vagas
- `POST /jobs` — Cadastro de vaga (RH)
- `POST /jobs/{id}/apply` — Aplicar para vaga

> **Atenção:** Para acessar os endpoints protegidos, informe o token JWT no header `Authorization: Bearer <token>`

## 🔄 Integração Kafka, n8n, Banco de Dados e IA

O fluxo de dados do sistema é totalmente integrado com automação e mensageria moderna, permitindo a **análise automática de compatibilidade entre currículos e vagas**. O funcionamento completo é:

### Fluxo de Processamento de Candidaturas

1. **Recepção de Dados pelo n8n:**  
   Um workflow no n8n recebe e trata as informações dos candidatos (como inscrições em vagas ou novos currículos), realizando validações e transformações de dados.

2. **Persistência Cloud:**  
   Após o tratamento, o n8n envia e salva esses dados em uma instância do banco de dados SQL Server hospedada na **Azure (cloud)**, garantindo alta disponibilidade e escalabilidade.

3. **Envio de Evento para Kafka:**  
   Assim que um candidato se aplica em uma vaga, a aplicação Java envia um evento assíncrono para o tópico Kafka `applications-submitted`, contendo todos os dados relevantes do currículo do candidato.

4. **Mensageria Assíncrona:**  
   O Kafka funciona como intermediário distribuído, garantindo que todas as candidaturas sejam processadas de maneira escalável, desacoplada e com tolerância a falhas. A configuração inclui retries automáticos e confirmação de entrega (acks=all).

5. **Análise de Compatibilidade com IA:**  
   Uma aplicação externa desenvolvida em **C#** consome os eventos do Kafka. Esta aplicação utiliza um **motor de Inteligência Artificial** para analisar automaticamente a compatibilidade entre o currículo do candidato e a vaga oferecida. A análise considera:
   - Habilidades técnicas e competências
   - Experiência profissional
   - Formação acadêmica
   - Certificações e cursos
   - Compatibilidade cultural e soft skills
   - Requisitos específicos da vaga

6. **Resultado para RH:**  
   O sistema de IA retorna uma **pontuação de compatibilidade** e informações detalhadas sobre o "match" entre candidato e vaga, permitindo que o RH priorize os candidatos mais alinhados e acelere o processo de seleção, **reduzindo significativamente o trabalho repetitivo de triagem manual**.

### Detalhes Técnicos Importantes

- **Produtor (Java/Spring Kafka):** O sistema Java é responsável por produzir eventos de candidatura no Kafka, utilizando Spring Kafka com serialização JSON e configurações de alta disponibilidade.

- **Consumidor (C#):** O serviço externo em C# é responsável por consumir e processar esses eventos de forma assíncrona, realizando a análise de compatibilidade sem impactar o desempenho do sistema principal.

- **Escalabilidade & Tolerância a Falhas:** O uso do Kafka garante que nenhuma candidatura seja perdida, mesmo em caso de falhas temporárias. O sistema permite processamento paralelo e escalabilidade horizontal.

- **Desacoplamento:** A análise de IA é completamente desacoplada do fluxo principal do sistema, permitindo que o sistema continue funcionando normalmente mesmo se o serviço de análise estiver temporariamente indisponível.

- **Monitoramento:** O Kafka UI está disponível para acompanhamento dos tópicos e eventos em `http://localhost:8090`, permitindo visualização em tempo real das mensagens processadas.

## Observações

- O projeto é acadêmico e visa demonstrar integração de autenticação moderna, mensageria, automações no n8n e containerização.
- O Kafka UI pode ser acessado em `http://localhost:8090` após subir o docker compose.
