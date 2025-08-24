package model;

import java.io.Serializable;

public class Professor extends Pessoa implements Serializable {
    
    public Professor(String nome, int idade, String dataNascimento, String sexo, String email, int contacto, String bi) {
        super(nome, idade, dataNascimento, sexo, email, contacto, bi);
    }
    private String disciplina;
    private int salario;

    public Professor(String disciplina, int salario, String nome, int idade, String dataNascimento, String sexo, String email, int contacto, String bi) {
        super(nome, idade, dataNascimento, sexo, email, contacto, bi);
        this.disciplina = disciplina;
        this.salario = salario;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    public int getSalario() {
        return salario;
    }

    public void setSalario(int salario) {
        this.salario = salario;
    }
     
    
}
