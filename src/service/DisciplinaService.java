package service;

import model.Disciplina;
import repository.DisciplinaRepository;

import java.util.List;

public class DisciplinaService {

    private DisciplinaRepository repository = new DisciplinaRepository();

    public void cadastrarDisciplina(Disciplina d) {
        repository.salvar(d);
    }

    public List<Disciplina> listarDisciplinas() {
        return repository.listar();
    }
}

