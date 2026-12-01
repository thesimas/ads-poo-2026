package ads.poo;

import java.time.LocalDate;
import java.util.ArrayList;

public class Usuario {
    private int id;
    private String nome;
    private ArrayList<Emprestimo> emprestimos;
    private static int contador = 1;

    public Usuario(String nome) {
        this.id = contador ++;
        this.nome = nome;
        this.emprestimos = new ArrayList<>();
    }

    public boolean pegarLivro(Livro livro) throws BibliotecaException{
        try {
            if(emprestimos.size() >= 3){
                throw new BibliotecaException("Você não pode pegar mais livros!");
            }
            for(Emprestimo emprestimo : emprestimos){
                if (emprestimo.getLivro().equals(livro)){
                    throw new BibliotecaException("Você já possui esse livro!");
                }
            }
            Emprestimo emprestimo = new Emprestimo(this, livro, LocalDate.now().plusDays(14));
            emprestimos.add(emprestimo);
            return true;
        } catch (BibliotecaException e) {
            throw new BibliotecaException("Erro: " + e.getCause());
        }
    }

    public boolean devolverLivro() throws BibliotecaException{
        try {

        }catch (BibliotecaException e){
            throw new BibliotecaException("Erro: " + e.getCause());
        }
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

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Usuario: ");
        sb.append(id).append("\n");
        sb.append("Nome: ").append(nome).append('\n');
        sb.append("Livros em Posse: ").append(emprestimos.size()).append('\n');
        for(Emprestimo emprestimo : emprestimos){
            sb.append("Livro: ").append(emprestimo.getLivro().getTitulo()).append("\n");
        }
        return sb.toString();
    }
}
