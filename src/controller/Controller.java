package controller;

import model.Aluno;
import model.Pessoa;
import controller.GestorAcademico;
import java.util.ArrayList;
import java.util.List;

public class Controller {

    public static final double MENSALIDADE_PADRAO = 25000.00; // 

    private List<Pessoa> pessoas;

    public Controller() {
        this.pessoas = GestorAcademico.carregarDados();
    }
   
    public void calcularMensalidadesDeAlunos() {
        for (Pessoa p : pessoas) {
            
            if (p instanceof Aluno) {
                Aluno aluno = (Aluno) p;
                double mensalidadeCalculada = aluno.calcularMensalidade(MENSALIDADE_PADRAO);
                System.out.println("Mensalidade de " + aluno.getNome() + ": " + mensalidadeCalculada + " MT");
            }
        }
    }
}