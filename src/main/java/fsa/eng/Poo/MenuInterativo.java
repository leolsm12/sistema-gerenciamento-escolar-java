package fsa.eng.Poo;

import fsa.eng.Poo.model.*;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class MenuInterativo {
    private static final List<Pessoa> pessoas = new ArrayList<>();
    private static final List<Disciplina> disciplinas = new ArrayList<>();
    private static final List<Turma> turmas = new ArrayList<>();
    private static final List<Matricula> matriculas = new ArrayList<>();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        carregarDadosIniciais();

        int opcao = -1;
        while (opcao != 0) {
            exibirMenu();
            try {
                System.out.print("Escolha uma opção: ");
                opcao = scanner.nextInt();
                scanner.nextLine(); // Limpa o buffer do Enter

                switch (opcao) {
                    case 1 -> cadastrarAluno(scanner);
                    case 2 -> cadastrarProfessor(scanner);
                    case 3 -> listarPerfisPolimorfismo();
                    case 4 -> matricularAlunoEmTurma(scanner);
                    case 5 -> lancarNota(scanner);
                    case 6 -> listarBoletins();
                    case 0 -> System.out.println("Encerrando o sistema escolar...");
                    default -> System.out.println("Opção inválida. Tente novamente.");
                }
            } catch (InputMismatchException e) {
                System.out.println("[ERRO DE ENTRADA]: Digite apenas números válidos.");
                scanner.nextLine(); // Descarta a entrada inválida
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("[ERRO DE REGRA DE NEGÓCIO]: " + e.getMessage());
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n================ SISTEMA ESCOLAR ================");
        System.out.println("1. Cadastrar Aluno");
        System.out.println("2. Cadastrar Professor");
        System.out.println("3. Listar Todas as Pessoas (Polimorfismo)");
        System.out.println("4. Matricular Aluno em Turma");
        System.out.println("5. Lançar Nota de Aluno");
        System.out.println("6. Consultar Boletins e Situações");
        System.out.println("0. Sair");
        System.out.println("=================================================");
    }

    private static void carregarDadosIniciais() {
        Professor prof = new Professor(10, "Fábio Ribeiro", "fabio@escola.edu.br", "Mestre", 8500.00);
        FuncionarioAdministrativo func = new FuncionarioAdministrativo(20, "Roberto Almeida", "roberto@escola.edu.br", 3500.00, "Secretário");
        Aluno alunoBase = new Aluno(1, "Ana Beatriz", "ana@escola.edu.br", "RA202601");

        pessoas.add(prof);
        pessoas.add(func);
        pessoas.add(alunoBase);

        Disciplina disc = new Disciplina("POO101", "Programação Orientada a Objetos", 80);
        disciplinas.add(disc);

        Turma turma = new Turma("TURMA-A", 2, disc, prof);
        turmas.add(turma);
    }

    private static void cadastrarAluno(Scanner scanner) {
        System.out.print("ID do Aluno: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("E-mail: ");
        String email = scanner.nextLine();
        System.out.print("Matrícula (RA): ");
        String ra = scanner.nextLine();

        Aluno novoAluno = new Aluno(id, nome, email, ra);
        pessoas.add(novoAluno);
        System.out.println("Aluno cadastrado com sucesso!");
    }

    private static void cadastrarProfessor(Scanner scanner) {
        System.out.print("ID do Professor: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("E-mail: ");
        String email = scanner.nextLine();
        System.out.print("Titulação: ");
        String titulacao = scanner.nextLine();
        System.out.print("Salário Base: ");
        double salario = scanner.nextDouble();
        scanner.nextLine();

        Professor novoProf = new Professor(id, nome, email, titulacao, salario);
        pessoas.add(novoProf);
        System.out.println("Professor cadastrado com sucesso!");
    }

    private static void listarPerfisPolimorfismo() {
        System.out.println("\n--- PERFIS CADASTRADOS ---");
        for (Pessoa p : pessoas) {
            System.out.println(p.exibirPerfil());
        }
    }

    private static void matricularAlunoEmTurma(Scanner scanner) {
        List<Aluno> alunos = new ArrayList<>();
        for (Pessoa p : pessoas) {
            if (p instanceof Aluno a) {
                alunos.add(a);
            }
        }

        if (alunos.isEmpty() || turmas.isEmpty()) {
            System.out.println("É necessário ter alunos e turmas cadastrados.");
            return;
        }

        System.out.println("\nSelecione o Aluno:");
        for (int i = 0; i < alunos.size(); i++) {
            System.out.println(i + " - " + alunos.get(i).getNome() + " (" + alunos.get(i).getMatricula() + ")");
        }
        int idxAluno = scanner.nextInt();
        scanner.nextLine();

        Turma turma = turmas.get(0); // Usa a turma padrão TURMA-A (limite de 2 vagas)
        Matricula novaMat = turma.matricularAluno(alunos.get(idxAluno));
        matriculas.add(novaMat);
        System.out.println("Matrícula efetuada na " + turma.getCodigoTurma() + "! Vagas restantes: " + turma.getVagasDisponiveis());
    }

    private static void lancarNota(Scanner scanner) throws IllegalAccessException {
        if (matriculas.isEmpty()) {
            System.out.println("Nenhuma matrícula ativa encontrada.");
            return;
        }

        System.out.println("\nSelecione a Matrícula:");
        for (int i = 0; i < matriculas.size(); i++) {
            Matricula m = matriculas.get(i);
            System.out.println(i + " - " + m.getAluno().getNome() + " | Turma: " + m.getTurma().getCodigoTurma());
        }
        int idxMat = scanner.nextInt();
        System.out.print("Informe a nota (0 a 10): ");
        double nota = scanner.nextDouble();
        scanner.nextLine();

        matriculas.get(idxMat).registrarNota(nota);
        System.out.println("Nota registrada! Situação atual: " + matriculas.get(idxMat).getSituacao());
    }

    private static void listarBoletins() {
        if (matriculas.isEmpty()) {
            System.out.println("Nenhuma matrícula registrada até o momento.");
            return;
        }
        System.out.println("\n--- BOLETINS ---");
        for (Matricula m : matriculas) {
            System.out.printf("Aluno: %s | Notas: %s | Média: %.2f | Situação: %s%n",
                    m.getAluno().getNome(), m.getNotas(), m.calcularMedia(), m.getSituacao());
        }
    }
}