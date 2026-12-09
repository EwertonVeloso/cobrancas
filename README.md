# cobrancas

Sistema de cobranças PIX integrado ao sandbox do ASAAS, desenvolvido para o Projeto Final de DAC.

## Módulos

| Módulo           | Descrição                                                        | Porta |
|------------------|------------------------------------------------------------------|-------|
| `postgres`       | Banco de dados PostgreSQL 16 (schema versionado com Flyway)      | -     |
| `charge-manager` | Cadastro de clientes e cobranças (api / business / infra, JDBC)  | 8080  |
| `charge-proxy`   | Intermediário entre o Charge Manager e o ASAAS (SOAP / JAX-WS)   | 8081  |

## Pré-requisitos

- Docker com Docker Swarm habilitado (não usamos docker-compose)

## Subindo o ambiente

1. Inicializar o Swarm (apenas na primeira vez):

```bash
docker swarm init
```

2. Construir as imagens (o Swarm não faz build):

```bash
docker build -t charge-manager:i1 ./charge-manager
docker build -t charge-proxy:i1 ./charge-proxy
```

3. Subir a stack:

```bash
docker stack deploy -c stack.yml cobrancas
```

4. Acompanhar os serviços (aguardar 1/1 em todos):

```bash
docker service ls
```

Para derrubar o ambiente:

```bash
docker stack rm cobrancas
```

## Testando a I1

### Rota de cliente (API → Business → Infra → PostgreSQL)

Cadastrar um cliente:

```bash
curl -X POST http://localhost:8080/clientes \
  -H "Content-Type: application/json" \
  -d '{"nome":"Maria Silva","email":"maria@exemplo.com","cpf":"123.456.789-00"}'
```

Resposta esperada (`201 Created`):

```json
{"id":1,"nome":"Maria Silva","email":"maria@exemplo.com","cpf":"123.456.789-00"}
```

Listar os clientes:

```bash
curl http://localhost:8080/clientes
```

Conferir o registro direto no banco:

```bash
docker exec -it $(docker ps -q -f name=cobrancas_postgres) \
  psql -U postgres -d chargemanager -c "SELECT * FROM clientes;"
```

### Charge Proxy (SOAP)

WSDL do serviço:

```bash
curl "http://localhost:8081/ws/charge-proxy?wsdl"
```

Chamar a operação `verificarStatus`:

```bash
curl -X POST http://localhost:8081/ws/charge-proxy \
  -H "Content-Type: text/xml" \
  -d '<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" xmlns:cp="http://chargeproxy.dac.com/">
        <soapenv:Body><cp:verificarStatus/></soapenv:Body>
      </soapenv:Envelope>'
```

Resposta esperada: um envelope SOAP com `<servico>charge-proxy</servico>` e `<situacao>ATIVO</situacao>`.
