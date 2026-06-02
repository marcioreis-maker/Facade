# FacadeViagens

Projeto Java console para simular a venda de um pacote de viagens usando o padrao de projeto Facade.

O cliente chama apenas a classe `CompraPacoteFacade`. A facade coordena os subsistemas de voo, hotel, carro e pagamento.

## Como rodar

```bash
./mvnw test
```

No Windows, use:

```bash
mvnw.cmd test
```

Para executar o programa, abra a classe `FacadeViagensApplication` no IntelliJ e rode o metodo `main`.
