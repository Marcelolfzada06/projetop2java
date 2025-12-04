import service.AlunoService;
import service.DisciplinaService;
import service.ProfessorService;
import service.RecommendationService;
import enums.Classificacao;
import model.Aluno;
import model.Disciplina;
import model.Professor;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProfessorService professorService = new ProfessorService();
        AlunoService alunoService = new AlunoService();
        DisciplinaService disciplinaService = new DisciplinaService();
        RecommendationService recomendacao = new RecommendationService();

        int opcao;

        do {
            System.out.println("\n===== MENU EDU SYNC =====");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Atualizar Aluno");
            System.out.println("3 - Deletar Aluno");
            System.out.println("4 - Cadastrar Professor");
            System.out.println("5 - Atualizar Professor");
            System.out.println("6 - Cadastrar Disciplina");
            System.out.println("7 - Matricular Aluno em Disciplina");
            System.out.println("8 - Registrar Nota");
            System.out.println("9 - Calcular Média");
            System.out.println("10 - Recomendação por Média");
            System.out.println("11 - Listar Alunos");
            System.out.println("12 - Listar Professores");
            System.out.println("13 - Listar Disciplinas");
            System.out.println("14 - Recomendação Inteligente (Classificação)");
            System.out.println("0 - Sair");

            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    System.out.println("Nome:");
                    String nome = sc.nextLine();

                    System.out.println("Idade:");
                    int idade = sc.nextInt();
                    sc.nextLine();

                    System.out.println("CPF:");
                    String cpf = sc.nextLine();

                    System.out.println("Matrícula:");
                    String matricula = sc.nextLine();

                    Aluno aluno = new Aluno(nome, idade, cpf, matricula);
                    alunoService.cadastrarAluno(aluno);
                    System.out.println("Aluno cadastrado!");
                    break;

                case 2:
                    System.out.println("Matrícula do aluno a atualizar:");
                    String matAtualizar = sc.nextLine();

                    System.out.println("Novo nome:");
                    String novoNome = sc.nextLine();

                    alunoService.atualizarAluno(matAtualizar, novoNome);
                    System.out.println("Aluno atualizado!");
                    break;

                case 3:
                    System.out.println("Matrícula do aluno a deletar:");
                    String matDel = sc.nextLine();

                    alunoService.deletarAluno(matDel);
                    System.out.println("Aluno deletado!");
                    break;

                case 4:
                    System.out.println("Nome do professor:");
                    String nomeP = sc.nextLine();

                    System.out.println("Idade:");
                    int idadeP = sc.nextInt();
                    sc.nextLine();

                    System.out.println("CPF:");
                    String cpfP = sc.nextLine();

                    System.out.println("Salário:");
                    double salario = sc.nextDouble();
                    sc.nextLine();

                    System.out.println("Matéria:");
                    String materia = sc.nextLine();

                    Professor p = new Professor(nomeP, idadeP, cpfP, salario, materia);
                    professorService.cadastrarProfessor(p);
                    System.out.println("Professor cadastrado!");
                    break;

                case 5:
                    System.out.println("Nome do professor a atualizar:");
                    String nomeAntigoP = sc.nextLine();

                    System.out.println("Novo nome:");
                    String novoNomeP = sc.nextLine();

                    professorService.atualizarProfessor(nomeAntigoP, novoNomeP);
                    System.out.println("Professor atualizado!");
                    break;

                case 6:
                    System.out.println("Nome da disciplina:");
                    String nomeD = sc.nextLine();

                    System.out.println("Carga horária:");
                    int carga = sc.nextInt();
                    sc.nextLine();

                    Disciplina d = new Disciplina(nomeD, carga);
                    disciplinaService.cadastrarDisciplina(d);

                    System.out.println("Disciplina cadastrada!");
                    break;

                case 7:
                    System.out.println("Matrícula do aluno:");
                    String matMat = sc.nextLine();

                    System.out.println("Disciplina:");
                    String discMat = sc.nextLine();

                    alunoService.registrarNota(matMat, discMat, 0.0);
                    System.out.println("Aluno matriculado!");
                    break;

                case 8:
                    System.out.println("Matrícula do aluno:");
                    String matNota = sc.nextLine();

                    System.out.println("Disciplina:");
                    String discNota = sc.nextLine();

                    System.out.println("Nota:");
                    double nota = sc.nextDouble();
                    sc.nextLine();

                    alunoService.registrarNota(matNota, discNota, nota);
                    System.out.println("Nota registrada!");
                    break;

                case 9:
                    System.out.println("Matrícula do aluno:");
                    String matMedia = sc.nextLine();

                    double media = alunoService.calcularMedia(matMedia);
                    Classificacao classifMedia = alunoService.classificarAluno(matMedia);

                    System.out.println("Média: " + media);
                    System.out.println("Classificação: " + classifMedia);
                    break;

                case 10:
                    System.out.println("Matrícula do aluno:");
                    String matRec = sc.nextLine();

                    double mediaRec = alunoService.calcularMedia(matRec);

                    System.out.println("Média: " + mediaRec);
                    System.out.println("Recomendação: " + recomendacao.recomendacaoMedia(mediaRec));
                    break;

                case 11:
                    alunoService.listarAlunos().forEach(System.out::println);
                    break;

                case 12:
                    professorService.listarProfessores().forEach(System.out::println);
                    break;

                case 13:
                    disciplinaService.listarDisciplinas().forEach(System.out::println);
                    break;

                case 14:
                    System.out.println("Matrícula do aluno:");
                    String matIA = sc.nextLine();

                    double mediaIA = alunoService.calcularMedia(matIA);
                    Classificacao c = alunoService.classificarAluno(matIA);

                    System.out.println("Média: " + mediaIA);
                    System.out.println("Classificação: " + c);
                    System.out.println("Recomendação Inteligente: " +
                            recomendacao.recomendacaoClassificacao(c));
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
