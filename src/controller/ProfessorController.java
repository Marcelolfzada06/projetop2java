package controller;

import model.Professor;
import service.ProfessorService;

import java.util.List;

public class ProfessorController {

    private ProfessorService service = new ProfessorService();

    public void cadastrarProfessor(Professor p) {
        service.cadastrarProfessor(p);
    }

    public List<Professor> listarProfessores() {
        return service.listarProfessores();
    }

    public void atualizarProfessor(String nome, String novoNome) {
        service.atualizarProfessor(nome, novoNome);
    }

    public void deletarProfessor(String nome) {
        service.deletarProfessor(nome);
    }
}
