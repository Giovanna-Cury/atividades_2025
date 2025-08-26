package fiap;

import java.util.Scanner;

public class RumoDigital {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bem-vindo ao sistema Beauty for All!");

        String nome;
        String endereco;
        String telefone;
        String historicoServicos;

        while (true) {
            System.out.print("\nNome: ");
            nome = scanner.nextLine();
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
            endereco = scanner.nextLine();
            if (endereco.isEmpty()) {
                System.out.println("Erro: O endereço não pode estar vazio.");
            } else {
                break;
            }
        }

        while (true) {
            System.out.print("Telefone: ");
            telefone = scanner.nextLine();
            if (telefone.isEmpty()) {
                System.out.println("Erro: O telefone não pode estar vazio.");
            } else if (!telefone.matches("\\d+")) {
                System.out.println("Erro: O telefone deve conter apenas números.");
            } else {
                break;
            }
        }

        System.out.print("Histórico de serviços (opcional): ");
        historicoServicos = scanner.nextLine();

        Sistema.cadastrarCliente(nome, endereco, telefone, historicoServicos);
    }

    static class Cliente {
        private String nome;
        private String endereco;
        private String telefone;
        private String historicoServicos;

        public Cliente(String nome, String endereco, String telefone, String historicoServicos) {
            this.nome = nome;
            this.endereco = endereco;
            this.telefone = telefone;
            this.historicoServicos = historicoServicos;
        }

        public String getNome() {
            return nome;
        }

        public String getEndereco() {
            return endereco;
        }

        public String getTelefone() {
            return telefone;
        }

        public String getHistoricoServicos() {
            return historicoServicos;
        }

        @Override
        public String toString() {
            return "Nome: " + nome + "\nEndereço: " + endereco + "\nTelefone: " + telefone + "\nHistórico de Serviços: " + historicoServicos;
        }
    }

    static class BancoDeDados {
        public void salvarCliente(Cliente cliente) {
            System.out.println("Dados do cliente registrados no banco de dados.");
        }
    }

    static class Sistema {
        private static BancoDeDados bancoDeDados = new BancoDeDados();

        public static void cadastrarCliente(String nome, String endereco, String telefone, String historicoServicos) {
            Cliente novoCliente = new Cliente(nome, endereco, telefone, historicoServicos);
            bancoDeDados.salvarCliente(novoCliente);
            System.out.println("Cliente cadastrado com sucesso!\n" + novoCliente);
        }
    }
}
