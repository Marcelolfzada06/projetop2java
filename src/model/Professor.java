package model;

public class Professor extends Pessoa {
    private double salario;
    private String materia;

    public Professor(String nome, int idade, String cpf, double salario, String materia) {
        super(nome, idade, cpf);
        this.salario = salario;
        this.materia = materia;
    }

    public double getSalario() { return salario; }
    public String getMateria() { return materia; }

    @Override
    public String toString() {
        return super.toString() + ", Salário: " + salario + ", Matéria: " + materia;
    }
}

