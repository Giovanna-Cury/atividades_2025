package fiap;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class BancoDeDados {
    private List<Cliente> clientes = new ArrayList<>();

    public void salvarCliente(Cliente cliente) {
        clientes.add(cliente);
        System.out.println("Cliente salvo com sucesso no banco de dados (simulado).");
    }

    public List<Cliente> listarClientes() {
        return clientes;
    }

    public void exportarClientesCSV() {
        String caminho = System.getProperty("user.home") + "/Desktop/clientes.csv";

        try (PrintWriter pw = new PrintWriter(new FileWriter(caminho))) {
            pw.println("Nome,Endereço,Telefone,Histórico de Serviços");
            for (Cliente c : clientes) {
                pw.printf("\"%s\",\"%s\",\"%s\",\"%s\"%n",
                        c.getNome(),
                        c.getEndereco(),
                        c.getTelefone(),
                        c.getHistoricoServicos().isEmpty() ? "N/A" : c.getHistoricoServicos());
            }

            System.out.println("\n✅ Exportação concluída!");
            System.out.println("📁 Arquivo salvo em: " + caminho);
        } catch (IOException e) {
            System.out.println("❌ Erro ao exportar: " + e.getMessage());
        }
    }
}
