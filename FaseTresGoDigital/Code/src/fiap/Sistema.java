package fiap;

public class Sistema {
    private static BancoDeDados bancoDeDados = new BancoDeDados();

    public static void cadastrarCliente(String nome, String endereco, String telefone, String historicoServicos) {
        Cliente cliente = new Cliente(nome, endereco, telefone, historicoServicos);
        bancoDeDados.salvarCliente(cliente);
        System.out.println(cliente);
    }
}
