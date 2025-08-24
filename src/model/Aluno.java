package model;

import java.io.Serializable;
import java.util.List;

public abstract class Aluno extends Pessoa implements Serializable {

    public Aluno(String nome, int idade, String dataNascimento, String sexo, String email, int contacto, String bi) {
        super(nome, idade, dataNascimento, sexo, email, contacto, bi);
    }
    protected String matricula;
    protected String curso;
    protected int codigoDeEstudante;
    protected int notaFinal;

    public Aluno(String matricula, String curso, int codigoDeEstudante, String nome, int idade, String dataNascimento, String sexo, String email, int contacto, String bi, int notaFinal) {
        super(nome, idade, dataNascimento, sexo, email, contacto, bi);
        this.matricula = matricula;
        this.curso = curso;
        this.codigoDeEstudante = codigoDeEstudante;
        this.notaFinal = (int) 0.0;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getCodigoDeEstudante() {
        return codigoDeEstudante;
    }

    public void setCodigoDeEstudante(int codigoDeEstudante) {
        this.codigoDeEstudante = codigoDeEstudante;
    }

    public int getNotaFinal() {
        return notaFinal;
    }

    public void setNotaFinal(int notaFinal) {
        this.notaFinal = notaFinal;
    }
    
    public abstract double calcularMensalidade(double mensalidadePAdrao);
   
    public abstract boolean ehDispensado();
}
