package org.example;

import org.example.dao.AluguelDAO;
import org.example.dao.ClienteDAO;
import org.example.dao.FilmeDAO;
import org.example.model.Aluguel;
import org.example.model.AluguelDevolucao;
import org.example.model.Cliente;
import org.example.model.Filme;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        inicio();
    }

    public static void inicio() {
        boolean sair = false;

        System.out.println("=== LOCADORA DE FILMES ===");
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Cadastrar filme");
        System.out.println("3 - Realizar aluguel");
        System.out.println("4 - Devolver filme");
        System.out.println("5 - Listar todos os clientes");
        System.out.println("6 - Listar todos os filmes");
        System.out.println("7 - Listar todos os aluguéis");
        System.out.println("8 - Listar aluguéis pendentes");
        System.out.println("9 - Listar filmes por cliente");
        System.out.println("10 - Listar clientes por filme");
        System.out.println("0. Sair");
        System.out.println();

        int opcao = SC.nextInt();
        SC.nextLine();

        switch (opcao) {
            case 1:
                cadastrarCliente();
                break;
            case 2:
                cadastrarFilme();
                break;
            case 3:
                alugarFilme();
                break;
            case 4:
                devolverFilme();
                break;
            case 5:
                listarTodosClientes();
                break;
            case 6:
                listarTodosFilmes();
                break;
            case 7:
                listarTodosAlugueis();
                break;
            case 8:
                listarAlugueisNaoDevolvidos();
                break;
            case 9:
                listarFilmesCliente;
                break;
            case 0:
                sair = true;
                break;
            default:
                System.out.println("Opção inválida. Tente novamente.");
        }

        if (!sair) {
            inicio();
        }
    }

    public static void cadastrarCliente() {
        System.out.println("Insira o nome do cliente: ");
        String nome = SC.nextLine();

        System.out.println("Insira o email do cliente: ");
        String email = SC.nextLine();

        Cliente cliente = new Cliente(nome, email);
        ClienteDAO dao = new ClienteDAO();
        dao.cadastrarCliente(cliente);

        System.out.println("Cliente cadastrado com sucesso!");
    }

    public static void cadastrarFilme() {
        System.out.println("Digite o título do filme: ");
        String titulo = SC.nextLine();

        System.out.println("Digite o gênero do filme: ");
        String genero = SC.nextLine();

        System.out.println("Digite o ano de lançamento do filme: ");
        int anoLancamento = SC.nextInt();
        SC.nextLine();

        Filme filme = new Filme(titulo, genero, anoLancamento);
        FilmeDAO dao = new FilmeDAO();
        dao.cadastrarFilme(filme);

        System.out.println("Filme cadastrado com sucesso!");
    }

    public static void alugarFilme() {
        ClienteDAO clienteDao = new ClienteDAO();
        List<Cliente> clientes = clienteDao.listarClientes();

        for (Cliente cliente : clientes) {
            System.out.println("Id: " + cliente.getId() + "\nNome: " + cliente.getNome() + "\nEmail: " + cliente.getEmail());
        }

        System.out.println("\nDigite o Id do cliente que irá fazer a locação: ");
        int clienteId = SC.nextInt();
        SC.nextLine();

        FilmeDAO filmeDAO = new FilmeDAO();
        List<Filme> filmes = filmeDAO.listarFilmes();

        for (Filme filme : filmes) {
            System.out.println("Id: " + filme.getId() + "\nTítulo: " + filme.getTitulo() + "\nGênero: " + filme.getGenero());
        }

        System.out.println("\nDigite o Id do filme que será alugado:");
        int idFilme = SC.nextInt();
        SC.nextLine();

        LocalDate data = LocalDate.now();
        Aluguel aluguel = new Aluguel(clienteId, idFilme, data, null);
        AluguelDAO aluguelDAO = new AluguelDAO();
        aluguelDAO.cadastrarAluguel(aluguel);

        System.out.println("Filme alugado com sucesso!");
    }

    public static void devolverFilme() {
        AluguelDAO aluguelDAO = new AluguelDAO();

        List<AluguelDevolucao> devolucoes = aluguelDAO.listarAlugueisDevolucoes();

        for (AluguelDevolucao devolucao : devolucoes) {
            System.out.println("Id Aluguel: " + devolucao.getId() + "\nTítulo do filme: " + devolucao.getTituloFilme() +
                    "\nNome do cliente: " + devolucao.getClienteNome());
        }

        System.out.println("\nDigite o Id do aluguel para devolução: ");
        int idAluguel = SC.nextInt();
        SC.nextLine();

        aluguelDAO.devolverFilme(idAluguel);

        System.out.println("Filme devolvido com sucesso!");
    }

    public static void listarTodosClientes() {
        ClienteDAO clienteDAO = new ClienteDAO();
        List<Cliente> clientes = clienteDAO.listarClientes();

        System.out.println("=== Listando todos os clientes... ===");

        for (Cliente cliente : clientes) {
            System.out.println("Id: " + cliente.getId() + "\nNome: " + cliente.getNome() + "\nEmail: " + cliente.getEmail());
            System.out.println("\n");
        }
    }

    public static void listarTodosFilmes() {
        FilmeDAO filmeDAO = new FilmeDAO();
        List<Filme> filmes = filmeDAO.listarFilmes();

        System.out.println("=== Listando todos os filmes... ===");

        for (Filme filme : filmes) {
            System.out.println("Id: " + filme.getId() + "\nTítulo: " + filme.getTitulo() + "\nGênero: " + filme.getGenero());
            System.out.println("\n");
        }
    }

    public static void listarTodosAlugueis() {
        AluguelDAO aluguelDAO = new AluguelDAO();
        List<Aluguel> alugueis = aluguelDAO.listarAlugueis();

        System.out.println("=== Listando todos os alugueis... ===");
        System.out.println("\n");

        for (Aluguel aluguel : alugueis) {
            String dataDevolucao = aluguel.getDataDevolucao() != null ? aluguel.getDataDevolucao().toString() : "Não devolvido";

            System.out.println("Id: " + aluguel.getId() + "\nId do cliente: " + aluguel.getClienteId() + "\nId do filme: " + aluguel.getFilmeId() + "\nData do aluguel: " + aluguel.getDataAluguel() + "\nData de devolução: " + dataDevolucao);
            System.out.println("\n");
        }
    }

    public static void listarAlugueisNaoDevolvidos() {
        AluguelDAO aluguelDAO = new AluguelDAO();
        List<Aluguel> alugueis = aluguelDAO.alugueisNaoDevolvidos();

        System.out.println("=== Listando todos os aluguéis pendentes... ===");
        System.out.println("\n");

        for (Aluguel aluguel : alugueis) {
            String dataDevolucao = aluguel.getDataDevolucao() != null ? aluguel.getDataDevolucao().toString() : "Não devolvido.";

            System.out.println("Id: " + aluguel.getId() + "\nId do cliente: " + aluguel.getClienteId() + "\nId do filme: " + aluguel.getFilmeId() +  "\nData de devolução: " + dataDevolucao);
            System.out.println("\n");
        }
    }

    public static void listarFilmesCliente() {

    }
}

