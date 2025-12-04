package model;

import java.util.HashMap;
import java.util.Map;

public class Aluno extends Pessoa {
    private String matricula;
    private Map<String, Double> notas = new HashMap<>();

    public Aluno(String nome, int idade, String cpf, String matricula) {
        super(nome, idade, cpf);
        this.matricula = matricula;
    }

    public String getMatricula() { return matricula; }
    public Map<String, Double> getNotas() { return notas; }

    @Override
    public String toString() {
        return super.toString() + ", Matrícula: " + matricula;
    }
}

