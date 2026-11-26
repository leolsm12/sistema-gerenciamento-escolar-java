package fsa.eng.Poo;

import fsa.eng.Poo.model.*;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IllegalAccessException {
        System.out.println("=== 1. INSTANCIANDO PESSOAS E DISCIPLINA ===");
        Aluno aluno1 = new Aluno(1, "Ana Beatriz", "ana.beatriz@escola.edu.br", "202601");
        Aluno aluno2 = new Aluno(2, "Carlos Eduardo", "carlos.eduardo@escola.edu.br", "202602");
        Aluno aluno3 = new Aluno(3, "Mariana Silva", "mariana.silva@escola.edu.br", "202603");

        Professor prof = new Professor(10, "Fábio Ribeiro", "fabio.ribeiro@escola.edu.br", "Mestre", 8500.00);
        FuncionarioAdministrativo func = new FuncionarioAdministrativo(20, "Roberto Almeida", "roberto.sec@escola.edu.br",3500.00,
                "Secretário Acadêmico");

        Disciplina disciplinaPOO = new Disciplina("POO101", "Programação Orientada a Objetos em Java", 80);
        System.out.println("Disciplina criada: " + disciplinaPOO.getResumo());

        System.out.println("\n=== 2. POLIMORFISMO COM LISTA DE PESSOA ===");
        // Lista tipada com a superclasse abstrata 'Pessoa' armazenando diferentes subclasses
        List<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(aluno1);
        pessoas.add(aluno2);
        pessoas.add(prof);
        pessoas.add(func);

        for (Pessoa p : pessoas) {
            // Cada objeto executa a sua própria versão sobrescrita (@Override) em tempo de execução
            System.out.println(p.exibirPerfil());
        }

        System.out.println("\n=== 3. TURMA, MATRÍCULAS E VALIDAÇÃO DE VAGAS ===");
        // Criando turma com limite de apenas 2 vagas para testar o bloqueio
        Turma turmaPOO = new Turma("TURMA-A", 2, disciplinaPOO, prof);

        Matricula matAna = turmaPOO.matricularAluno(aluno1);
        System.out.println("Matrícula realizada: " + aluno1.getNome() + " | Vagas restantes: " + turmaPOO.getVagasDisponiveis());

        Matricula matCarlos = turmaPOO.matricularAluno(aluno2);
        System.out.println("Matrícula realizada: " + aluno2.getNome() + " | Vagas restantes: " + turmaPOO.getVagasDisponiveis());

        // Tentativa de matricular 3º aluno além do limite de vagas
        try {
            turmaPOO.matricularAluno(aluno3);
        } catch (IllegalStateException e) {
            System.out.println("[ERRO TRATADO - VAGAS]: " + e.getMessage());
        }

        System.out.println("\n=== 4. LANÇAMENTO DE NOTAS, MÉDIA E SITUAÇÃO ===");
        matAna.registrarNota(8.5);
        matAna.registrarNota(9.0);

        matCarlos.registrarNota(4.5);
        matCarlos.registrarNota(5.0);

        // Testando também a sobrecarga de construtor da Matricula (com lista inicial de 1 nota -> EM CURSO)
        Turma turmaExtra = new Turma("TURMA-B", 5, disciplinaPOO, prof);
        Matricula matMariana = new Matricula(aluno3, turmaExtra, List.of(7.5));

        exibirBoletim(matAna);
        exibirBoletim(matCarlos);
        exibirBoletim(matMariana);

        System.out.println("\n=== 5. TESTE DE NOTA INVÁLIDA (< 0 OU > 10) ===");
        try {
            matAna.registrarNota(11.5);
        } catch (IllegalArgumentException e) {
            System.out.println("[ERRO TRATADO - NOTA]: " + e.getMessage());
        }

        System.out.println("\n=== 6. PERFIS ATUALIZADOS APÓS NOTAS ===");
        System.out.println(aluno1.exibirPerfil());
        System.out.println(aluno2.exibirPerfil());
    }

    private static void exibirBoletim(Matricula m) {
        System.out.printf("Aluno: %-16s | Turma: %s | Notas: %-12s | Média: %.2f | Situação: %s%n",
                m.getAluno().getNome(),
                m.getTurma().getCodigoTurma(),
                m.getNotas(),
                m.calcularMedia(),
                m.getSituacao());
    }

}