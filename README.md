### API para aprendizado em JAVA Quarkus

- Java 21 (LTS)
- Quarkus 3.32.2
- Hibernate Panache (ORM/Active Record)
- H2 Database (In-memory)
- Jakarta REST (JAX-RS)

### Como Executar o Projeto
#### Requisitos: Java 21 e o Maven instalados.
```bash 
mvn quarkus:dev
```
API: http://localhost:8080
---

1. Abrir Nova Conta
Cria um novo registro de cliente no banco de dados.
```
    URL: /conta
    Método: POST
    Corpo (JSON):
```
```JSON
{
  "numero": "123-4",
  "cliente": "Zoser",
  "saldo": 1500.0
}

    Resposta Esperada: 201 Created
```

2. Consultar Saldo
Busca as informações detalhadas de uma conta específica.
```
    URL: /conta/{numero}/saldo
    Método: GET
    Exemplo: GET /conta/123-4/saldo
    Resposta Esperada: 200 OK ou 404 Not Found
```

3. Realizar Transferência (PIX)
Executa a lógica de débito em conta através de um serviço injetado.
```
    URL: /conta/pix
    Método: POST
    Corpo (JSON):
```
```JSON
{
  "contaOrigem": "123-4",
  "valor": 500.0
}
    Respostas: * 200 OK: Transação concluída.
        400 Bad Request: Saldo insuficiente ou conta inexistente.
```


### Exemplos de (curl)
#### Ex 01: Criar a conta do Zoser
```Bash
curl -X POST http://localhost:8080/conta \
-H "Content-Type: application/json" \
-d '{"numero": "123-4", "cliente": "Zoser", "saldo": 2000.0}'
```

#### Ex 02: Consultar se a conta foi persistida
```Bash
curl http://localhost:8080/conta/123-4/saldo
```

#### Ex 03: Realizar um PIX com sucesso
```Bash
curl -X POST http://localhost:8080/conta/pix \
-H "Content-Type: application/json" \
-d '{"contaOrigem": "123-4", "valor": 500.0}'
```

#### Ex 04: Validar se o saldo diminuiu para 1500
```Bash
curl http://localhost:8080/conta/123-4/saldo
```
---

- Injeção de Dependência: Uso de @Inject para desacoplar a lógica de negócio do transporte (REST).
- Gestão de Transação: Uso de @Transactional para garantir a atomicidade das operações no banco.
- Active Record: Simplificação do acesso a dados estendendo PanacheEntity.