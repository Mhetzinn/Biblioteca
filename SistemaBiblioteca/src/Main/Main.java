package Main;

import Livros.Model.Livro;
import Livros.Domain.Gener;
import Livros.Regras.Emprestimo;
import Usuario.Usuario;
import Usuario.Func;



public class Main {
    public static void main(String[] args){
        Usuario user1 = new Usuario("Matheus", 15, "Matheus@gmail.com", Func.ALUNO);

        Livro livro1 = new Livro("Código Limpo", "Robert C. Martin", 89.90, Gener.TECNOLOGIA, 2008, "978-8576082675");
        Livro livro2 = new Livro("Duna", "Frank Herbert", 65.00, Gener.FICCAO, 1965, "978-8547000240");

        Emprestimo emprestimo = new Emprestimo(livro1, user1, user1.getDiasMax());
        emprestimo.DevolverEmprestimo();




    }
}
