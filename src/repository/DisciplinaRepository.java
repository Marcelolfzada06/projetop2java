package repository;

import model.Disciplina;
import java.util.ArrayList;
import java.util.List;

public class DisciplinaRepository {
    private List<Disciplina> disciplinas = new ArrayList<>();

    public void salvar(Disciplina d) {
        disciplinas.add(d);
    }

    public List<Disciplina> listar() {
        return disciplinas;
    }
}

