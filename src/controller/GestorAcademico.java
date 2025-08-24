package controller;
import model.Pessoa;
import java.io.*;
import java.util.ArrayList;
import java.util.List;


public class GestorAcademico {

    
    private static final String NOME_FICHEIRO = "dadosacademicos.dat";

    public static void gravarDados(List<Pessoa> pessoas) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NOME_FICHEIRO))) {
            oos.writeObject(pessoas);
            System.out.println("Dados académicos gravados com sucesso!");
        } catch (IOException e) {
            System.err.println("Erro ao gravar os dados: " + e.getMessage());
        }
    }

    
    @SuppressWarnings("unchecked")
    public static List<Pessoa> carregarDados() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(NOME_FICHEIRO))) {
            System.out.println("Dados académicos carregados com sucesso!");
            return (List<Pessoa>) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("Ficheiro de dados não encontrado. Criando um novo ficheiro.");
            return new ArrayList<>();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar os dados: " + e.getMessage());
            return new ArrayList<>();
        }
    }
}
