package online;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SafeMap {

    static class Abrigo {
        int id;
        String nome;
        String endereco;
        int capacidadeTotal;
        int capacidadeAtual;

        public Abrigo(int id, String nome, String endereco, int capacidadeTotal) {
            this.id = id;
            this.nome = nome;
            this.endereco = endereco;
            this.capacidadeTotal = capacidadeTotal;
            this.capacidadeAtual = capacidadeTotal;
        }
    }

    private static final List<Abrigo> abrigos = new ArrayList<>();
    private static int contadorId = 1;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean executando = true;

        while (executando) {
            System.out.println("Olá! Bem-vindo ao SafeMap.");
            System.out.println("Aqui, ajudamos você a cuidar de sua comunidade em situações de emergência.");
            System.out.println("--------------------------------------------------");
            System.out.println("next step:");
            System.out.println("1️ Cadastrar um novo abrigo");
            System.out.println("2️ Ver a lista de abrigos cadastrados");
            System.out.println("3️ Simular o risco de um desastre natural");
            System.out.println("4️ Exit");
            System.out.print("Digite o número: ");

            int opcao = -1;
            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
                continue;
            }

            switch (opcao) {
                case 1:
                    cadastrarAbrigo(sc);
                    break;
                case 2:
                    listarAbrigos(sc);
                    break;
                case 3:
                    simularIA(sc);
                    break;
                case 4:
                    System.out.println("Muito obrigado por usar o SafeMap. Até logo!");
                    executando = false;
                    break;
                default:
                    System.out.println("Essa opção não existe. Tente novamente.");
            }
        }
    }

    private static void cadastrarAbrigo(Scanner sc) {
        System.out.println("Vamos cadastrar um novo abrigo para ajudar quem precisa.");

        String nome = "";
        while (true) {
            System.out.print("Por favor, digite o nome do abrigo (ou 'voltar' para retornar ao menu): ");
            nome = sc.nextLine().trim();
            if (nome.equalsIgnoreCase("voltar")) {
                System.out.println("Voltando ao menu principal.");
                return;
            }
            if (nome.isEmpty()) {
                System.out.println("O nome do abrigo não pode ficar vazio.");
                continue;
            }
            if (nome.matches(".*\\d.*")) { 
                System.out.println("O nome não pode conter números.");
                continue;
            }
            break;
        }

        String endereco = "";
        while (true) {
            System.out.print("Endereço do abrigo (ou 'voltar' para retornar ao menu): ");
            endereco = sc.nextLine().trim();
            if (endereco.equalsIgnoreCase("voltar")) {
                System.out.println("Voltando ao menu principal.");
                return;
            }
            if (endereco.isEmpty()) {
                System.out.println("O endereço não pode ficar vazio. Por favor, preencha.");
                continue;
            }
            //if (endereco.matches(".*\\d.*")) {
              //  System.out.println("O endereço não pode conter números.");
               // continue;
           // }
            break;
        }

        int capacidade = -1;
        while (true) {
            System.out.print("🔹 Qual é a capacidade total do abrigo? (número de pessoas que pode receber) ");
            String entrada = sc.nextLine().trim();
            if (entrada.equalsIgnoreCase("voltar")) {
                System.out.println("Voltando ao menu principal.");
                return;
            }
            try {
                capacidade = Integer.parseInt(entrada);
                if (capacidade <= 0) {
                    System.out.println("Insira um número maior que zero.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Por favor, digite apenas números.");
            }
        }

        Abrigo novoAbrigo = new Abrigo(contadorId++, nome, endereco, capacidade);
        abrigos.add(novoAbrigo);

        System.out.println("Parabéns! O abrigo \"" + nome + "\" foi cadastrado com sucesso.");
    }

    private static void listarAbrigos(Scanner sc) {
        System.out.println("Aqui estão os abrigos cadastrados até agora:");

        if (abrigos.isEmpty()) {
            System.out.println("Ainda não há nenhum abrigo registrado.");
            System.out.println("Você pode cadastrar um agora mesmo escolhendo a opção 1 no menu.");
            return;
        }

        for (Abrigo abrigo : abrigos) {
            System.out.println("🔹 ID: " + abrigo.id);
            System.out.println("   Nome: " + abrigo.nome);
            System.out.println("   Endereço: " + abrigo.endereco);
            System.out.println("   Vagas disponíveis: " + abrigo.capacidadeAtual);
            System.out.println("--------------------------------------------------");
        }

        System.out.println("Pressione Enter para voltar ao menu principal...");
        sc.nextLine();  // Enter to come back
    }

    private static void simularIA(Scanner sc) {
        System.out.println("Vamos simular as condições climáticas atuais para verificar riscos.");

        double temperatura = -100;
        while (true) {
            System.out.print("Informe a temperatura atual (entre -50°C e 60°C): ");
            String entrada = sc.nextLine().trim();
            try {
                temperatura = Double.parseDouble(entrada);
                if (temperatura < -50 || temperatura > 60) {
                    System.out.println("Essa temperatura não parece correta. Tente novamente.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido para temperatura.");
            }
        }

        double umidade = -1;
        while (true) {
            System.out.print("Digite a umidade relativa do ar (em %, de 0 a 100): ");
            String entrada = sc.nextLine().trim();
            try {
                umidade = Double.parseDouble(entrada);
                if (umidade < 0 || umidade > 100) {
                    System.out.println("Informe um valor entre 0 e 100 para a umidade.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite apenas números.");
            }
        }

        System.out.println("Analisando os dados informados...");

        if (temperatura > 40 && umidade < 20) {
            System.out.println("Atenção! Risco alto de incêndio florestal detectado.");
            System.out.println("Por favor, fique alerta e siga as orientações das autoridades.");
        } else if (temperatura > 35 && umidade < 30) {
            System.out.println("Condições estão favoráveis a incêndios. Mantenha-se atento.");
        } else {
            System.out.println("Situação estável no momento.");
            System.out.println("Isso acontece porque a temperatura e umidade estão dentro de níveis seguros,");
            System.out.println("o que diminui bastante as chances de um desastre climático agora.");
        }
    }
}