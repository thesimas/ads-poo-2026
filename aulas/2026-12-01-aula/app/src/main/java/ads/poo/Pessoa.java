package ads.poo;

public abstract class Pessoa {
    private int id;
    private static int contador = 1;
    private String nome;
    private ArrayList<Venda> vendas;

    public Pessoa(String nome) {
        this.id = contador ++;
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public static int getContador() {
        return contador;
    }

    public static void setContador(int contador) {
        Pessoa.contador = contador;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Venda> getVendas() {
        return vendas;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Pessoa{");
        sb.append("ID: ").append(id);
        sb.append("Nome: ").append(nome).append('\'');
        sb.append("Compras realizadas: ").append(vendas.size());
        return sb.toString();
    }
}
