package fsa.eng.Poo.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Turma {
    private String codigoTurma;
    private int limiteVagas;
    private Disciplina disciplina;
    private Professor professor;
    private List<Matricula> matriculas;

    public Turma(String codigoTurma, int limiteVagas, Disciplina disciplina, Professor professor) {
        this.codigoTurma = codigoTurma;
        this.limiteVagas = limiteVagas;
        this.disciplina = disciplina;
        this.professor = professor;
        this.matriculas = new ArrayList<>();

    }

    public Matricula matricularAluno(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno inválido para matrícula.");
        }
        if (this.matriculas.size() >= this.limiteVagas) {
            throw new IllegalStateException("Turma " + this.codigoTurma + " sem vagas disponíveis (limite: " + this.limiteVagas + ").");
        }
        for (Matricula m : this.matriculas) {
            if (m.getAluno().getMatricula().equals(aluno.getMatricula())) {
                throw new IllegalStateException("O aluno " + aluno.getNome() + " já está matriculado nesta turma.");
            }
        }

        Matricula novaMatricula = new Matricula(aluno, this);
        this.matriculas.add(novaMatricula);
        return novaMatricula;
    }

    public int getVagasDisponiveis() {
        return this.limiteVagas - this.matriculas.size();
    }

    public String getCodigoTurma() {
        return codigoTurma;
    }

    public void setCodigoTurma(String codigoTurma) {
        if (codigoTurma == null || codigoTurma.isBlank()) {
            throw new IllegalArgumentException("O código da turma não pode ser vazio.");
        }
        this.codigoTurma = codigoTurma;
    }

    public int getLimiteVagas() {
        return limiteVagas;
    }

    public void setLimiteVagas(int limiteVagas) {
        if (limiteVagas <= 0) {
            throw new IllegalArgumentException("O limite de vagas deve ser maior que zero.");
        }
        this.limiteVagas = limiteVagas;
    }

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(Disciplina disciplina) {
        if (disciplina == null) {
            throw new IllegalArgumentException("A turma precisa estar vinculada a uma disciplina.");
        }
        this.disciplina = disciplina;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        if (professor == null) {
            throw new IllegalArgumentException("A turma precisa estar vinculada a um professor.");
        }
        this.professor = professor;
    }

    public List<Matricula> getMatriculas() {
        return Collections.unmodifiableList(matriculas);
    }
}
