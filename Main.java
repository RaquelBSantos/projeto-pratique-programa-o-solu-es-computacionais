import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Evento> eventos = new ArrayList<>();
        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        cadastrarEvento(scanner, eventos);
                        break;
                    case 2:
                        listarEventos(eventos);
                        break;
                    case 0:
                        System.out.println("Saindo do sistema...");
                        break;
                    default:
                        System.out.println("Opção inválida! Tente novamente.");
                        break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Erro: por favor, digite um número válido.");
                opcao = -1;
            }
            System.out.println(); 
        }

        scanner.close();
    }

    public static void exibirMenu() {
        System.out.println("---- SISTEMA DE GERENCIAMENTO DE EVENTOS ----");
        System.out.println("1 - Cadastrar novo evento");
        System.out.println("2 - Listar todos os eventos");
        System.out.println("3 - Participar de um evento (A fazer)");
        System.out.println("4 - Cancelar participação (A fazer)");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void cadastrarEvento(Scanner scanner, List<Evento> eventos) {
        System.out.println("\n--- Cadastro de Novo Evento ---");
        System.out.print("Nome do evento: ");
        String nome = scanner.nextLine();

        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();

        System.out.print("Categoria: ");
        String categoria = scanner.nextLine();

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        LocalDateTime horario = null;
        while (horario == null) {
            System.out.print("Data e Hora do evento (formato dd/MM/yyyy HH:mm): ");
            String dataHoraString = scanner.nextLine();
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
                horario = LocalDateTime.parse(dataHoraString, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Formato de data e hora inválido! Por favor, use o formato dd/MM/yyyy HH:mm.");
            }
        }

        Evento novoEvento = new Evento(nome, endereco, categoria, horario, descricao);
        eventos.add(novoEvento);

        System.out.println("Evento '" + nome + "' cadastrado com sucesso!");
    }

    private static void listarEventos(List<Evento> eventos) {
        System.out.println("\n--- Lista de Eventos Cadastrados ---");

        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento cadastrado no momento.");
            return;
        }
        List<Evento> eventosOrdenados = new ArrayList<>(eventos);

        eventosOrdenados.sort(Comparator.comparing(Evento::getHorario));

        for (Evento evento : eventosOrdenados) {
            System.out.println(evento);
        }
    }
}