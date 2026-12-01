# Checklist de entrega — MS-AV-03

- [ ] Repositório público no GitHub
- [ ] `ticket-service` cria e consulta chamados
- [ ] Chamado TECNICO chega ao `technical-service` via Kafka
- [ ] Chamado FINANCEIRO chega ao `financial-service` via Kafka
- [ ] PUT técnico atualiza os campos posteriores
- [ ] PUT financeiro atualiza os campos posteriores
- [ ] `/historico` retorna os eventos do chamado
- [ ] Config Server responde as configurações dos 3 serviços
- [ ] Cada serviço usa banco H2 próprio
- [ ] `docker compose up --build` sobe o ambiente
- [ ] README e coleção Postman incluídos
