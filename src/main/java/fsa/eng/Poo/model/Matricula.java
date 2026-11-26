package fsa.eng.Poo.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Matricula {
    private Aluno aluno;
    private Turma turma;
    private List<Double> notas;
    private String situacao;

    public Matricula(Aluno aluno, Turma turma) {
        if (aluno == null || turma == null) {
            throw new IllegalArgumentException("Aluno e Turma são obrigatórios na matrícula.");
        }
        this.aluno = aluno;
        this.turma = turma;
        this.notas = new ArrayList<>();
        this.situacao = "EM CURSO";
    }

    // TODO: Documentar no relatório o uso de sobrecarga de construtores e encadeamento com 'this(aluno, turma)', reaproveitando as validações do construtor principal sem duplicar código.
    // Sobrecarga de construtor: permite iniciar matrícula já com notas lançadas
    public Matricula(Aluno aluno, Turma turma, List<Double> notasIniciais) throws IllegalAccessException {
        this(aluno, turma); // Reaproveita o construtor principal com 'this()'
        if (notasIniciais != null) {
            for (double nota : notasIniciais) {
                registrarNota(nota);
            }
        }
    }

    public void registrarNota(double nota) throws IllegalAccessException {
        if (nota < 0.0 || nota > 10.0) {
            throw new IllegalArgumentException("Nota inválida (" + nota + "). Informe um valor entre 0.0 e 10.0.");
        }
        this.notas.add(nota);
        this.aluno.adicionarNota(nota); // Sincroniza com o histórico geral do aluno
        atualizarSituacao();
    }

    public double calcularMedia() {
        if (this.notas.isEmpty()) {
            return 0.0;
        }
        double soma = 0.0;
        for (double nota : this.notas) {
            soma += nota;
        }
        return soma / this.notas.size();
    }

    public void atualizarSituacao() {
        if (this.notas.size() < 2) {
            this.situacao = "EM CURSO";
        } else if (calcularMedia() >= 6.0) {
            this.situacao = "APROVADO";
        } else {
            this.situacao = "REPROVADO";
        }
    }

    public Aluno getAluno() {
        return aluno;
    }

    public Turma getTurma() {
        return turma;
    }

    public List<Double> getNotas() {
        return Collections.unmodifiableList(notas);
    }

    public String getSituacao() {
        return situacao;
    }
}
