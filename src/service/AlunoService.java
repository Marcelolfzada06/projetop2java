package service;

import enums.Classificacao;
import model.Aluno;
import repository.AlunoRepository;

import java.util.List;

public class AlunoService {

    private AlunoRepository repository = new AlunoRepository();

    public void cadastrarAluno(Aluno a) {
        repository.salvar(a);
    }

    public List<Aluno> listarAlunos() {
        return repository.listar();
    }

    public void atualizarAluno(String matricula, String novoNome) {
        Aluno a = repository.buscarPorMatricula(matricula);
        if (a != null) {
            a.setNome(novoNome);
        }
    }

    public void deletarAluno(String matricula) {
        repository.deletar(matricula);
    }

    public void registrarNota(String matricula, String disciplina, double nota) {
        Aluno a = repository.buscarPorMatricula(matricula);
        if (a != null) {
            a.getNotas().put(disciplina, nota);


        }
    }

    public double calcularMedia(String matricula) {
        Aluno a = repository.buscarPorMatricula(matricula);
        if (a == null || a.getNotas().isEmpty()) return 0.0;

        return a.getNotas().values().stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0.0);


    }

    // NOVO — CLASSIFICAÇÃO
    public Classificacao classificarAluno(String matricula) {
        double media = calcularMedia(matricula);
        return (media >= 7) ? Classificacao.APROVADO : Classificacao.REPROVADO;
    }

    public Aluno buscarPorMatricula(String matricula) {
        return repository.buscarPorMatricula(matricula);
    }
}


