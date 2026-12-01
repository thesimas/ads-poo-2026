package ads.poo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.logging.Handler;

public class Biblioteca {
    private HashMap<Integer, Usuario> usuarios;
    private HashMap<String, Livro> livros;

    public Biblioteca() {
        this.usuarios = new HashMap<>();
        this.livros = new HashMap<>();
    }

    public boolean cadastrarLivro(Livro livro) throws BibliotecaException{
        if (livro == null) {
            throw new BibliotecaException("O livro não pode ser nulo.");
        }

        if (livros.containsKey(livro.getIsbn())) {
            throw new BibliotecaException("Já existe um livro com esse ISBN.");
        }

        livros.put(livro.getIsbn(), livro);
        return true;
    }

    public boolean removerLivro(Livro livro){
        if (livro == null) {
            throw new BibliotecaException("O livro não pode ser nulo.");
        }

        if (!livros.containsKey(livro.getIsbn())) {
            throw new BibliotecaException("Não existe um livro com esse ISBN em nosso banco de dados.");
        }

        livros.remove(livro.getIsbn());
        return true;
    }

    public boolean atualizarLivro(Livro livro){
        if (livro == null) {
            throw new BibliotecaException("O livro não pode ser nulo.");
        }

        if (!livros.containsKey(livro.getIsbn())) {
            throw new BibliotecaException("Não existe um livro com esse ISBN em nosso banco de dados.");
        }

        livros.remove(livro.getIsbn());
        return true;
    }

    public boolean buscarLivro(String isbn){

    }

    public boolean cadastrarUsuario(String nome) throws BibliotecaException{
    }


}
