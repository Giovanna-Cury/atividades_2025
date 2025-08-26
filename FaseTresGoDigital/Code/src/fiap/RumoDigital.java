package fiap;

import java.util.Scanner;

public class RumoDigital {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bem-vindo ao sistema Beauty for All!");

        String nome, endereco, telefone, historicoServicos;

        while (true) {
            System.out.print("\nNome: ");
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
        scanner.close();
    }
}
