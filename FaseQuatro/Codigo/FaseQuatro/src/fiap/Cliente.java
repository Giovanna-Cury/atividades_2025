package fiap;

public class Cliente {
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

    public String getNome() { return nome; }
    public String getEndereco() { return endereco; }
    public String getTelefone() { return telefone; }
    public String getHistoricoServicos() { return historicoServicos; }

    @Override
    public String toString() {
        return "\nCliente Cadastrado:\n" +
               "Nome: " + nome + "\n" +
               "Endereço: " + endereco + "\n" +
               "Telefone: " + telefone + "\n" +
               "Histórico de Serviços: " + (historicoServicos.isEmpty() ? "N/A" : historicoServicos);
    }
}
