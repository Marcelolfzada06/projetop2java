package repository;

import model.Aluno;
import java.util.ArrayList;
import java.util.List;

public class AlunoRepository {
    private List<Aluno> alunos = new ArrayList<>();

    public void salvar(Aluno a) {
        alunos.add(a);
    }

    public List<Aluno> listar() {
        return alunos;
    }

    public Aluno buscarPorMatricula(String matricula) {
        return alunos.stream()
                .filter(a -> a.getMatricula().equalsIgnoreCase(matricula))
                .findFirst()
                .orElse(null);
    }

    public void deletar(String matricula) {
        alunos.removeIf(a -> a.getMatricula().equalsIgnoreCase(matricula));
    }
}

