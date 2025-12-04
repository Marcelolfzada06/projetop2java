package repository;

import model.Professor;
import java.util.ArrayList;
import java.util.List;

public class ProfessorRepository {

    private List<Professor> professores = new ArrayList<>();

    public void salvar(Professor p) {
        professores.add(p);
    }

    public List<Professor> listar() {
        return professores;
    }

    public Professor buscarPorNome(String nome) {
        for (Professor p : professores) {
            if (p.getNome().equalsIgnoreCase(nome))
                return p;
        }
        return null;
    }

    public void deletar(String nome) {
        professores.removeIf(p -> p.getNome().equalsIgnoreCase(nome));
    }
}

