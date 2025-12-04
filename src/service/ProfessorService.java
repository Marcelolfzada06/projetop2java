package service;

import model.Professor;
import repository.ProfessorRepository;

import java.util.List;

public class ProfessorService {

    private ProfessorRepository repository = new ProfessorRepository();

    public void cadastrarProfessor(Professor p) {
        repository.salvar(p);
    }

    public List<Professor> listarProfessores() {
        return repository.listar();
    }

    public void atualizarProfessor(String nome, String novoNome) {
        Professor p = repository.buscarPorNome(nome);
        if (p != null) {
            p.setNome(novoNome);
        }
    }

    public void deletarProfessor(String nome) {
        repository.deletar(nome);
    }
}

