package Usuario;

import Livros.Regras.CalcularMulta;

import java.time.LocalDate;

public class Usuario implements CalcularMulta {
    private String nome;
    private int idade;
    private String email;
    private Func status;
    private int QntdLivro;
    private int DiasMax;
    private double Multa;
    private double TaxaAtraso;

    public Usuario(String nome, int idade, String email, Func status){
        this.nome = nome;
        this.idade = idade;
        this.email = email;
        this.status = status;

        if (status == Func.ALUNO){
            this.QntdLivro = 5;
            this.DiasMax = 14;
        }
        if (status == Func.PROFESSOR){
            this.QntdLivro = 10;
            this.DiasMax = 30;
        }
        if (status == Func.LEITOR_COMUM){
            this.QntdLivro = 1;
            this.DiasMax = 7;
        }
    }

    @Override
    public double getMulta(long diasAtraso) {
        if (diasAtraso <= 0){
            return 0.0;
        } else {
            if (status == Func.ALUNO){
                this.TaxaAtraso = 1.50;
            } else if (status == Func.PROFESSOR) {
                this.TaxaAtraso = 0.50;
            } else if (status == Func.LEITOR_COMUM) {
                this.TaxaAtraso = 2.75;
            }
            this.Multa = TaxaAtraso * diasAtraso;
            return Multa;
        }
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getEmail() {
        return email;
    }

    public Func getStatus() {
        return status;
    }
    public int getDiasMax() {
        return DiasMax;
    }

    public int getQntdLivro() {
        return QntdLivro;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setStatus(Func status) {
        this.status = status;
    }

    public void setDiasMax(int diasMax) {
        DiasMax = diasMax;
    }

    public void setQntdLivro(int qntdLivro) {
        QntdLivro = qntdLivro;
    }
}
