package main;

import model.*;
import service.EventoService;

import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EventoService eventoService = new EventoService();

        System.out.println("=== Cadastro de Usuário ===");
        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Cidade: ");
        String cidade = sc.nextLine();

        Usuario usuario = new Usuario(nome, email, cidade);

        int opcao;

        do {
            System.out.println("\n1 - Cadastrar Evento");
            System.out.println("2 - Listar Eventos");
            System.out.println("3 - Participar de Evento");
            System.out.println("4 - Meus Eventos");
            System.out.println("5 - Cancelar Participação");
            System.out.println("0 - Sair");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.print("Nome: ");
                    String nomeEvento = sc.nextLine();

                    System.out.print("Endereço: ");
                    String endereco = sc.nextLine();

                    System.out.println("Categoria:");
                    for (Categoria c : Categoria.values()) {
                        System.out.println(c);
                    }
                    Categoria categoria = Categoria.valueOf(sc.nextLine().toUpperCase());

                    System.out.print("Data (YYYY-MM-DDTHH:MM): ");
                    LocalDateTime horario = LocalDateTime.parse(sc.nextLine());

                    System.out.print("Descrição: ");
                    String descricao = sc.nextLine();

                    Evento evento = new Evento(nomeEvento, endereco, categoria, horario, descricao);
                    eventoService.adicionarEvento(evento);

                    break;

                case 2:
                    eventoService.listarEventos();
                    break;

                case 3:
                    eventoService.listarEventos();
                    System.out.print("Escolha índice: ");
                    int i = sc.nextInt();
                    usuario.confirmarEvento(eventoService.getEventos().get(i));
                    break;

                case 4:
                    usuario.getEventosConfirmados().forEach(System.out::println);
                    break;

                case 5:
                    usuario.getEventosConfirmados().forEach(System.out::println);
                    System.out.print("Escolha índice: ");
                    int j = sc.nextInt();
                    usuario.cancelarEvento(usuario.getEventosConfirmados().get(j));
                    break;
            }

        } while (opcao != 0);

        System.out.println("Encerrado!");
    }
}
