package fiap;

public class Sistema {
    private static BancoDeDados bancoDeDados = new BancoDeDados();

    public static void cadastrarCliente(String nome, String endereco, String telefone, String historicoServicos) {
        Cliente cliente = new Cliente(nome, endereco, telefone, historicoServicos);
        bancoDeDados.salvarCliente(cliente);
        System.out.println(cliente);
    }

    public static void exportarClientes() {
        bancoDeDados.exportarClientesCSV();
    }

    public static void listarClientes() {
        System.out.println("\n--- Lista de Clientes Cadastrados ---");
        var lista = bancoDeDados.listarClientes();
        if (lista.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        } else {
            for (Cliente c : lista) {
                System.out.println(c);
                System.out.println("-----------------------------------");
                try {
                    Thread.sleep(800);
                } catch (InterruptedException e) {
                    System.out.println("Erro ao pausar.");
                }
            }
        }
    }
}
