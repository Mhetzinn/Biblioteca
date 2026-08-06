package Livros.Model;

import Livros.Domain.Gener;
import Livros.Domain.Status;

public class Livro {
    String nome;
    String autor;
    double preco;
    Gener genero;
    int anoPub;
    Status status;
    String isbn;

    public Livro(String nome, String autor, double preco, Gener genero, int anoPub, String isbn){
        this.nome = nome;
        this.autor = autor;
        this.preco = preco;
        this.genero = genero;
        this.anoPub = anoPub;
        this.status = Status.DISPONIVEL;
        this.isbn = isbn;
    }

    public String getNome() {
        return nome;
    }

    public Gener getGenero() {
        return genero;
    }

    public double getPreco() {
        return preco;
    }

    public int getAnoPub() {
        return anoPub;
    }

    public Status getStatus() {
        return status;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setGenero(Gener genero) {
        this.genero = genero;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setAnoPub(int anoPub) {
        this.anoPub = anoPub;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
