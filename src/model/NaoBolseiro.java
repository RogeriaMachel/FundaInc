package model;

import java.io.Serializable;

public class NaoBolseiro extends Aluno implements Serializable {

    public NaoBolseiro(String matricula, String curso, int codigoDeEstudante, String nome, int idade, String dataNascimento, String sexo, String email, int contacto, String bi, int notaFinal) {
        super(matricula, curso, codigoDeEstudante, nome, idade, dataNascimento, sexo, email, contacto, bi, notaFinal);
    }

    @Override
    public double calcularMensalidade(double mensalidadePadrao) {
        return mensalidadePadrao;
        }

    @Override
    public boolean ehDispensado() {
        return getNotaFinal()>= 14.0;
     }

}