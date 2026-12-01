
package school.sptech.view;

import school.sptech.*;
import school.sptech.service.EnciclopediaService;

import java.util.List;
import java.util.Scanner;

public class Menu {

    private final Scanner leitor = new Scanner(System.in);
    private final EnciclopediaService service = new EnciclopediaService();

    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.exibirMenu();
    }

    public void exibirMenu() {

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("\n======================================");
            System.out.println("       CRÔNICAS DA TERRA-MÉDIA");
            System.out.println("======================================");
            System.out.println("1 - Consultar trilogias");
            System.out.println("2 - Consultar filmes");
            System.out.println("3 - Consultar personagens");
            System.out.println("4 - Consultar acontecimentos");
            System.out.println("5 - Consultar batalhas");
            System.out.println("6 - Consultar localidades");
            System.out.println("7 - Consultar artefatos");
            System.out.println("8 - Consultar relações entre personagens");
            System.out.println("0 - Sair");
            System.out.println("======================================");

            opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {

                case 1:
                    consultarTrilogias();
                    break;

                case 2:
                    consultarFilmes();
                    break;

                case 3:
                    consultarPersonagens();
                    break;

                case 4:
                    consultarEventos();
                    break;

                case 5:
                    consultarBatalhas();
                    break;

                case 6:
                    consultarLocalidades();
                    break;

                case 7:
                    consultarArtefatos();
                    break;

                case 8:
                    consultarRelacoes();
                    break;

                case 0:
                    System.out.println("\nEncerrando a enciclopédia...");
                    System.out.println("Obrigado por explorar a Terra-média!");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }

        leitor.close();
    }

    // CONSULTAR TRILOGIAS

    private void consultarTrilogias() {

        List<Trilogia> trilogias = service.listarTrilogias();

        System.out.println("\n=== TRILOGIAS ===");

        if (trilogias.isEmpty()) {
            System.out.println("Nenhuma trilogia encontrada.");
            return;
        }

        for (Trilogia trilogia : trilogias) {
            trilogia.exibirDetalhes();
            System.out.println("------------------------------");
        }
    }

    // CONSULTAR FILMES

    private void consultarFilmes() {

        System.out.println("\n=== FILMES ===");
        System.out.println("1 - Todos os filmes");
        System.out.println("2 - Filmes de O Hobbit");
        System.out.println("3 - Filmes de O Senhor dos Anéis");

        int opcao = lerInteiro("Escolha uma opção: ");

        List<Filme> filmes;

        switch (opcao) {

            case 1:
                filmes = service.listarFilmes();
                break;

            case 2:
                filmes = service.listarFilmesPorTrilogia(1);
                break;

            case 3:
                filmes = service.listarFilmesPorTrilogia(2);
                break;

            default:
                System.out.println("Opção inválida!");
                return;
        }

        if (filmes.isEmpty()) {
            System.out.println("Nenhum filme encontrado.");
            return;
        }

        for (Filme filme : filmes) {
            filme.exibirDetalhes();
            System.out.println("------------------------------");
        }
    }

    // CONSULTAR PERSONAGENS

    private void consultarPersonagens() {

        System.out.println("\n=== PERSONAGENS ===");
        System.out.println("1 - Todos os personagens");
        System.out.println("2 - Personagens de um filme");
        System.out.println("3 - Buscar personagem pelo ID");

        int opcao = lerInteiro("Escolha uma opção: ");

        List<Personagem> personagens;

        switch (opcao) {

            case 1:
                personagens = service.listarPersonagens();
                exibirPersonagens(personagens);
                break;

            case 2:

                List<Filme> filmes = service.listarFilmes();

                if (filmes.isEmpty()) {
                    System.out.println("Nenhum filme encontrado.");
                    return;
                }

                for (Filme filme : filmes) {
                    System.out.println(
                            filme.getId() + " - " + filme.getTitulo()
                    );
                }

                int idFilme = lerInteiro("Digite o ID do filme: ");

                personagens = service.listarPersonagensPorFilme(idFilme);
                exibirPersonagens(personagens);
                break;

            case 3:

                int idPersonagem = lerInteiro("Digite o ID do personagem: ");

                Personagem personagem =
                        service.buscarPersonagem(idPersonagem);

                if (personagem == null) {
                    System.out.println("Personagem não encontrado.");
                } else {
                    personagem.exibirFicha();
                }
                break;

            default:
                System.out.println("Opção inválida!");
        }
    }

    private void exibirPersonagens(List<Personagem> personagens) {

        if (personagens.isEmpty()) {
            System.out.println("Nenhum personagem encontrado.");
            return;
        }

        for (Personagem personagem : personagens) {
            personagem.exibirFicha();
            System.out.println("------------------------------");
        }
    }

    // CONSULTAR EVENTOS

    private void consultarEventos() {

        System.out.println("\n=== ACONTECIMENTOS ===");
        System.out.println("1 - Todos os acontecimentos");
        System.out.println("2 - Acontecimentos de um filme");

        int opcao = lerInteiro("Escolha uma opção: ");

        List<Evento> eventos;

        switch (opcao) {

            case 1:
                eventos = service.listarEventos();
                break;

            case 2:

                List<Filme> filmes = service.listarFilmes();

                for (Filme filme : filmes) {
                    System.out.println(
                            filme.getId() + " - " + filme.getTitulo()
                    );
                }

                int idFilme = lerInteiro("Digite o ID do filme: ");

                eventos = service.listarEventosPorFilme(idFilme);
                break;

            default:
                System.out.println("Opção inválida!");
                return;
        }

        if (eventos.isEmpty()) {
            System.out.println("Nenhum acontecimento encontrado.");
            return;
        }

        for (Evento evento : eventos) {
            evento.exibirDetalhes();
            System.out.println("------------------------------");
        }
    }

    // CONSULTAR BATALHAS

    private void consultarBatalhas() {

        List<Batalha> batalhas = service.listarBatalhas();

        System.out.println("\n=== BATALHAS ===");

        if (batalhas.isEmpty()) {
            System.out.println("Nenhuma batalha encontrada.");
            return;
        }

        for (Batalha batalha : batalhas) {
            batalha.exibirResultado();
            System.out.println("------------------------------");
        }
    }

    // CONSULTAR LOCALIDADES

    private void consultarLocalidades() {

        List<Localidade> localidades = service.listarLocalidades();

        System.out.println("\n=== LOCALIDADES DA TERRA-MÉDIA ===");

        if (localidades.isEmpty()) {
            System.out.println("Nenhuma localidade encontrada.");
            return;
        }

        for (Localidade localidade : localidades) {
            localidade.exibirDetalhes();
            System.out.println("------------------------------");
        }
    }

    // CONSULTAR ARTEFATOS

    private void consultarArtefatos() {

        System.out.println("\n=== ARTEFATOS ===");
        System.out.println("1 - Todos os artefatos");
        System.out.println("2 - Artefatos de um personagem");

        int opcao = lerInteiro("Escolha uma opção: ");

        List<Artefato> artefatos;

        switch (opcao) {

            case 1:
                artefatos = service.listarArtefatos();
                break;

            case 2:

                List<Personagem> personagens =
                        service.listarPersonagens();

                for (Personagem personagem : personagens) {
                    System.out.println(
                            personagem.getId() + " - " + personagem.getNome()
                    );
                }

                int idPersonagem =
                        lerInteiro("Digite o ID do personagem: ");

                artefatos =
                        service.listarArtefatosPorPersonagem(idPersonagem);
                break;

            default:
                System.out.println("Opção inválida!");
                return;
        }

        if (artefatos.isEmpty()) {
            System.out.println("Nenhum artefato encontrado.");
            return;
        }

        for (Artefato artefato : artefatos) {
            artefato.exibirDetalhes();
            System.out.println("------------------------------");
        }
    }

    // CONSULTAR RELAÇÕES ENTRE PERSONAGENS

    private void consultarRelacoes() {

        System.out.println("\n=== RELAÇÕES ENTRE PERSONAGENS ===");
        System.out.println("1 - Todas as relações");
        System.out.println("2 - Relações de um personagem");

        int opcao = lerInteiro("Escolha uma opção: ");

        List<RelacaoPersonagem> relacoes;

        switch (opcao) {

            case 1:
                relacoes = service.listarRelacoes();
                break;

            case 2:

                List<Personagem> personagens =
                        service.listarPersonagens();

                for (Personagem personagem : personagens) {
                    System.out.println(
                            personagem.getId() + " - " + personagem.getNome()
                    );
                }

                int idPersonagem =
                        lerInteiro("Digite o ID do personagem: ");

                relacoes =
                        service.listarRelacoesPorPersonagem(idPersonagem);
                break;

            default:
                System.out.println("Opção inválida!");
                return;
        }

        if (relacoes.isEmpty()) {
            System.out.println("Nenhuma relação encontrada.");
            return;
        }

        for (RelacaoPersonagem relacao : relacoes) {
            relacao.exibirRelacao();
            System.out.println("------------------------------");
        }
    }

    // VALIDAR ENTRADAS DO USUÁRIO

    private int lerInteiro(String mensagem) {

        while (true) {

            System.out.print(mensagem);

            String entrada = leitor.nextLine();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException erro) {
                System.out.println(
                        "Digite apenas um número inteiro válido."
                );
            }
        }
    }
}
