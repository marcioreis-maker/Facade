package com.marcio.facadeviagens;

import com.marcio.facadeviagens.facade.CompraPacoteFacade;
import com.marcio.facadeviagens.model.CompraPacoteRequest;
import com.marcio.facadeviagens.model.Comprador;
import com.marcio.facadeviagens.model.FormaPagamento;
import com.marcio.facadeviagens.model.FormatadorMoeda;
import com.marcio.facadeviagens.model.PacoteViagem;
import com.marcio.facadeviagens.model.TipoCarro;
import com.marcio.facadeviagens.model.TipoQuarto;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FacadeViagensApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Venda de pacote de viagens");
        System.out.println("-------------------------");

        // O cliente informa os dados. A regra do pacote fica escondida na Facade.
        List<Comprador> compradores = lerCompradores(scanner);

        System.out.print("Assento do voo (exemplo: 1A, 4C, 12F): ");
        String assento = scanner.nextLine();

        TipoQuarto tipoQuarto = lerTipoQuarto(scanner);
        int diariasHotel = lerInteiro(scanner, "Quantidade de diarias do hotel: ");

        TipoCarro tipoCarro = lerTipoCarro(scanner);
        int diariasCarro = lerInteiro(scanner, "Quantidade de diarias do carro: ");

        FormaPagamento formaPagamento = lerFormaPagamento(scanner);
        int parcelas = 1;
        if (formaPagamento == FormaPagamento.CREDITO) {
            parcelas = lerInteiro(scanner, "Parcelas no credito (1 a 6): ");
        }

        CompraPacoteRequest request = new CompraPacoteRequest(
                compradores,
                assento,
                tipoQuarto,
                diariasHotel,
                tipoCarro,
                diariasCarro,
                formaPagamento,
                parcelas
        );

        CompraPacoteFacade facade = new CompraPacoteFacade();
        PacoteViagem pacote = facade.comprarPacote(request);

        imprimirResumo(pacote);
    }

    private static List<Comprador> lerCompradores(Scanner scanner) {
        int quantidade = lerInteiro(scanner, "Quantidade de pessoas: ");
        List<Comprador> compradores = new ArrayList<>();

        for (int i = 1; i <= quantidade; i++) {
            System.out.println("Comprador " + i);
            System.out.print("Nome: ");
            String nome = scanner.nextLine();
            System.out.print("CPF: ");
            String cpf = scanner.nextLine();
            compradores.add(new Comprador(nome, cpf));
        }

        return compradores;
    }

    private static TipoQuarto lerTipoQuarto(Scanner scanner) {
        System.out.println("Tipo de quarto:");
        System.out.println("1 - Simples");
        System.out.println("2 - Executivo");
        System.out.println("3 - Suite presidencial");
        int opcao = lerInteiro(scanner, "Opcao: ");
        return TipoQuarto.porOpcao(opcao);
    }

    private static TipoCarro lerTipoCarro(Scanner scanner) {
        System.out.println("Tipo de carro:");
        System.out.println("1 - Economico");
        System.out.println("2 - Executivo");
        System.out.println("3 - Luxo");
        int opcao = lerInteiro(scanner, "Opcao: ");
        return TipoCarro.porOpcao(opcao);
    }

    private static FormaPagamento lerFormaPagamento(Scanner scanner) {
        System.out.println("Forma de pagamento:");
        System.out.println("1 - Pix");
        System.out.println("2 - Boleto");
        System.out.println("3 - Debito");
        System.out.println("4 - Credito");
        int opcao = lerInteiro(scanner, "Opcao: ");
        return FormaPagamento.porOpcao(opcao);
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        System.out.print(mensagem);
        int valor = Integer.parseInt(scanner.nextLine());

        if (valor <= 0) {
            throw new IllegalArgumentException("O valor informado precisa ser maior que zero.");
        }

        return valor;
    }

    private static void imprimirResumo(PacoteViagem pacote) {
        System.out.println();
        System.out.println("Resumo da compra");
        System.out.println("----------------");

        System.out.println("Compradores:");
        for (Comprador comprador : pacote.getCompradores()) {
            System.out.println("- " + comprador.getNome() + " | CPF: " + comprador.getCpf());
        }

        System.out.println();
        System.out.println("Voo: assento " + pacote.getReservaVoo().getAssento()
                + " | " + pacote.getReservaVoo().getClasseVoo().getDescricao()
                + " | " + pacote.getReservaVoo().getLadoAeronave()
                + " | " + pacote.getReservaVoo().getPosicaoAssento().getDescricao()
                + " | " + FormatadorMoeda.formatar(pacote.getReservaVoo().getValor()));

        System.out.println("Hotel: " + pacote.getReservaHotel().getTipoQuarto().getDescricao()
                + " | " + pacote.getReservaHotel().getDiarias() + " diaria(s)"
                + " | " + pacote.getReservaHotel().getQuantidadePessoas() + " pessoa(s)"
                + " | " + FormatadorMoeda.formatar(pacote.getReservaHotel().getValor()));

        System.out.println("Carro: " + pacote.getReservaCarro().getTipoCarro().getDescricao()
                + " | " + pacote.getReservaCarro().getDiarias() + " diaria(s)"
                + " | " + FormatadorMoeda.formatar(pacote.getReservaCarro().getValor()));

        System.out.println("Forma de pagamento: " + pacote.getResultadoPagamento().getDescricaoPagamento());
        System.out.println("Valor do pacote: " + FormatadorMoeda.formatar(pacote.getValorPacote()));
        System.out.println("Desconto/acrescimo: " + FormatadorMoeda.formatar(pacote.getResultadoPagamento().getAjuste()));
        System.out.println("Valor final: " + FormatadorMoeda.formatar(pacote.getResultadoPagamento().getValorFinal()));
    }
}
