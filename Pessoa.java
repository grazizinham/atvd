public class Pessoa {
    private String nome;
    private String numero; // Mantendo como String para generalidade
    private String cidade;
    private String uf;

    public Pessoa(String nome, String numero, String cidade, String uf) {
        this.nome = nome;
        this.numero = numero;
        this.cidade = cidade;
        this.uf = uf;
    }

    // Getters
    public String getNome() { return nome; }
    public String getNumero() { return numero; }
    public String getCidade() { return cidade; }
    public String getUf() { return uf; }

    @Override
    public String toString() {
        return "Nome: " + nome + ", Número: " + numero + ", Cidade: " + cidade + ", UF: " + uf;
    }
}