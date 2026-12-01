package ads.poo;

public class Produtos {
    private int id;
    private static int contador;
    private String nome;
    private double valor;

    public Produtos(String nome, double valor) {
        this.id = contador ++;
        this.nome = nome;
        this.valor = valor;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append("Produto - ").append(nome).append("\n");
        sb.append("Id: ").append(id).append("\n");
        sb.append("Valor: ").append(valor);
        return sb.toString();
    }
}
