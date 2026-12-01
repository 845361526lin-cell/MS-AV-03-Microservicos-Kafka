# MS-AV-03 — Microserviços + Kafka

Solução para **MS-AV-03-Microserviços-Kafka — Sistema Gerenciamento Chamados**.

## Arquitetura

- `ticket-service` — porta **8081**: recebe e persiste chamados, registra histórico e publica no Kafka.
- `technical-service` — porta **8082**: consome `chamado-tecnico` e mantém sua própria base H2.
- `financial-service` — porta **8083**: consome `chamado-financeiro` e mantém sua própria base H2.
- `config-server` — porta **8888**: centraliza porta, Kafka e H2 dos três serviços.
- Kafka — porta **9092**.

Cada microsserviço possui seu próprio banco H2 em memória.

## Observação sobre `/historico`

O enunciado exige `GET /api/chamados/{id}/historico`, mas não define o formato dos eventos. Esta solução registra dois eventos objetivos: `CHAMADO_ABERTO` e `ENCAMINHADO_TECNICO_VIA_KAFKA` ou `ENCAMINHADO_FINANCEIRO_VIA_KAFKA`.

## Subir tudo com Docker

Pré-requisito: Docker Desktop.

```bash
docker compose up --build
```

Para encerrar:

```bash
docker compose down
```

## Config Server

Teste as configurações centralizadas:

- http://localhost:8888/ticket-service/default
- http://localhost:8888/technical-service/default
- http://localhost:8888/financial-service/default

## Fluxo técnico

### 1. Abrir chamado técnico

```bash
curl -X POST http://localhost:8081/api/chamados \
  -H 'Content-Type: application/json' \
  -d '{
    "nomeCliente":"Ana Silva",
    "email":"ana@email.com",
    "telefone":"11999999999",
    "categoria":"TECNICO",
    "descricao":"Internet sem conexão desde ontem"
  }'
```

O `ticket-service` salva o chamado e publica `{id,nomeCliente,descricao}` no tópico `chamado-tecnico`.

Depois consulte:

```bash
curl http://localhost:8082/api/chamados/tecnico
```

Atualize os dados técnicos (troque `1` pelo ID criado):

```bash
curl -X PUT http://localhost:8082/api/chamados/tecnico/1 \
  -H 'Content-Type: application/json' \
  -d '{
    "tipoConexao":"FIBRA",
    "velocidadeContratada":500,
    "velocidadeInformada":30,
    "possuiSinal":true,
    "enderecoInstalacao":"Rua das Flores, 100",
    "necessitaVisita":true
  }'
```

## Fluxo financeiro

### 2. Abrir chamado financeiro

```bash
curl -X POST http://localhost:8081/api/chamados \
  -H 'Content-Type: application/json' \
  -d '{
    "nomeCliente":"Bruno Souza",
    "email":"bruno@email.com",
    "telefone":"11888888888",
    "categoria":"FINANCEIRO",
    "descricao":"Pagamento da fatura ainda não foi reconhecido"
  }'
```

Consulte:

```bash
curl http://localhost:8083/api/chamados/financeiro
```

Atualize (troque `2` pelo ID criado):

```bash
curl -X PUT http://localhost:8083/api/chamados/financeiro/2 \
  -H 'Content-Type: application/json' \
  -d '{
    "numeroFatura":"FAT-2026-001",
    "valorFatura":149.90,
    "dataVencimento":"2026-11-10",
    "dataPagamento":"2026-11-09",
    "formaPagamento":"PIX"
  }'
```

## Endpoints obrigatórios

### ticket-service
- `POST /api/chamados`
- `GET /api/chamados/{id}`
- `GET /api/chamados`
- `GET /api/chamados/{id}/historico`

### technical-service
- `PUT /api/chamados/tecnico/{id}`
- `GET /api/chamados/tecnico/{id}`
- `GET /api/chamados/tecnico`

### financial-service
- `PUT /api/chamados/financeiro/{id}`
- `GET /api/chamados/financeiro/{id}`
- `GET /api/chamados/financeiro`

## H2 Consoles

- Ticket: http://localhost:8081/h2-console — JDBC `jdbc:h2:mem:ticketdb`
- Técnico: http://localhost:8082/h2-console — JDBC `jdbc:h2:mem:technicaldb`
- Financeiro: http://localhost:8083/h2-console — JDBC `jdbc:h2:mem:financialdb`

Usuário `sa`, senha vazia.

## Postman

Importe `MS-AV-03.postman_collection.json`. Os requests de criação salvam automaticamente os IDs em variáveis da coleção.
