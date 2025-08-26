package fiap;

import java.util.Scanner;

public class RumoDigital {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean executando = true;

        System.out.println("Bem-vindo ao sistema Beauty for All!");

        while (executando) {
            System.out.println("\n--- Menu ---");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Exportar clientes para Excel (CSV)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1":
                    cadastrarCliente(scanner);
                    break;
                case "2":
                    Sistema.listarClientes();
                    break;
                case "3":
                    Sistema.exportarClientes();
                    break;
                case "0":
                    executando = false;
                    System.out.println("Encerrando o sistema.");
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
        }

        scanner.close();
    }

    private static void cadastrarCliente(Scanner scanner) {
        String nome, endereco, telefone, historicoServicos;

        while (true) {
            System.out.print("Nome: ");
            nome = scanner.nextLine().trim();
            if (nome.isEmpty()) {
                System.out.println("Erro: O nome não pode estar vazio.");
            } else if (!nome.matches("[a-zA-ZÀ-ÿ\\s]+")) {
                System.out.println("Erro: O nome não pode conter números ou caracteres especiais.");
            } else {
                break;
            }
        }

        while (true) {
            System.out.print("Endereço: ");
            endereco = scanner.nextLine().trim();
            if (endereco.isEmpty()) {
                System.out.println("Erro: O endereço não pode estar vazio.");
            } else {
                break;
            }
        }

        while (true) {
            System.out.print("Telefone: ");
            telefone = scanner.nextLine().trim();
            if (telefone.isEmpty()) {
                System.out.println("Erro: O telefone não pode estar vazio.");
            } else if (!telefone.matches("\\d{10,11}")) {
                System.out.println("Erro: O telefone deve conter apenas números (10 ou 11 dígitos).");
            } else {
                break;
            }
        }

        System.out.print("Histórico de serviços (opcional): ");
        historicoServicos = scanner.nextLine().trim();

        Sistema.cadastrarCliente(nome, endereco, telefone, historicoServicos);
    }
}
