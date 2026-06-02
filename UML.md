# UML - FacadeViagens

```mermaid
classDiagram
    class FacadeViagensApplication {
        +main(String[] args) void
    }

    class CompraPacoteFacade {
        -vooSubsystem VooSubsystem
        -hotelSubsystem HotelSubsystem
        -carroSubsystem CarroSubsystem
        -pagamentoSubsystem PagamentoSubsystem
        +comprarPacote(CompraPacoteRequest request) PacoteViagem
    }

    class VooSubsystem {
        +reservarPassagem(String assentoInformado) ReservaVoo
    }

    class HotelSubsystem {
        +reservarQuarto(TipoQuarto tipoQuarto, int quantidadePessoas, int diarias) ReservaHotel
    }

    class CarroSubsystem {
        +reservarCarro(TipoCarro tipoCarro, int diarias) ReservaCarro
    }

    class PagamentoSubsystem {
        +calcularPagamento(double valorBase, FormaPagamento formaPagamento, int parcelasCredito) ResultadoPagamento
    }

    class CompraPacoteRequest {
        -compradores List~Comprador~
        -assento String
        -tipoQuarto TipoQuarto
        -diariasHotel int
        -tipoCarro TipoCarro
        -diariasCarro int
        -formaPagamento FormaPagamento
        -parcelasCredito int
    }

    class PacoteViagem {
        -compradores List~Comprador~
        -reservaVoo ReservaVoo
        -reservaHotel ReservaHotel
        -reservaCarro ReservaCarro
        -valorPacote double
        -resultadoPagamento ResultadoPagamento
    }

    class Comprador {
        -nome String
        -cpf String
    }

    class ReservaVoo {
        -assento String
        -classeVoo ClasseVoo
        -ladoAeronave String
        -posicaoAssento PosicaoAssento
        -valor double
    }

    class ReservaHotel {
        -tipoQuarto TipoQuarto
        -quantidadePessoas int
        -diarias int
        -valor double
    }

    class ReservaCarro {
        -tipoCarro TipoCarro
        -diarias int
        -valor double
    }

    class ResultadoPagamento {
        -formaPagamento FormaPagamento
        -parcelas int
        -valorBase double
        -ajuste double
        -valorFinal double
    }

    FacadeViagensApplication ..> CompraPacoteFacade : usa
    FacadeViagensApplication ..> CompraPacoteRequest : cria
    FacadeViagensApplication ..> PacoteViagem : imprime

    CompraPacoteFacade ..> VooSubsystem : coordena
    CompraPacoteFacade ..> HotelSubsystem : coordena
    CompraPacoteFacade ..> CarroSubsystem : coordena
    CompraPacoteFacade ..> PagamentoSubsystem : coordena
    CompraPacoteFacade ..> PacoteViagem : retorna

    VooSubsystem ..> ReservaVoo : cria
    HotelSubsystem ..> ReservaHotel : cria
    CarroSubsystem ..> ReservaCarro : cria
    PagamentoSubsystem ..> ResultadoPagamento : cria

    CompraPacoteRequest --> Comprador
    PacoteViagem --> Comprador
    PacoteViagem --> ReservaVoo
    PacoteViagem --> ReservaHotel
    PacoteViagem --> ReservaCarro
    PacoteViagem --> ResultadoPagamento
```

