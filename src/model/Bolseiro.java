package model;

import java.io.Serializable;

public class Bolseiro extends Aluno implements Serializable {

    public Bolseiro(String matricula, String curso, int codigoDeEstudante, String nome, int idade, String dataNascimento, String sexo, String email, int contacto, String bi, int notaFinal) {
        super(matricula, curso, codigoDeEstudante, nome, idade, dataNascimento, sexo, email, contacto, bi, notaFinal);
    }

    @Override
    public double calcularMensalidade(double mensalidadePadrao) {
        if (getNotaFinal() >= 16.0) {
            return 0.0;
        } else {
            return mensalidadePadrao / 2.0;
        }
    }

    @Override
    public boolean ehDispensado() {
        return getNotaFinal()>= 16.0;
    }
    
    
    
}
