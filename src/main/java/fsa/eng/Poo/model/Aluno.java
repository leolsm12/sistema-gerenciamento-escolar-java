package fsa.eng.Poo.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Aluno extends Pessoa {

    private String matricula;
    private List<Double> notas;

    public Aluno(int id, String nome, String email, String matricula) {
        super (id, nome, email);
        setMatricula(matricula);
        this.notas = new ArrayList<>();
    }

    public void adicionarNota(double nota) throws IllegalAccessException {
        if (nota < 0.0 || nota > 10.0) {
            throw new IllegalAccessException("Nota inválida: " + nota + ". A nota deve estar entre 0 e 10.");
        }
        this.notas.add(nota);
    }
    
    public void adicionarNota(double... novasNotas) throws IllegalAccessException {
        for (double nota : novasNotas) {
            adicionarNota(nota);
        }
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

    @Override
    public String exibirPerfil() {
        return "[ALUNO] " + super.apresentar()
                + String.format(" | Matrícula: RA%s | Média Geral: %.2f", this.matricula, calcularMedia());
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        if (matricula == null || matricula.isBlank()) {
            throw new IllegalArgumentException("A matrícula não pode ser vazia.");
        }
        this.matricula = matricula;
    }


    public List<Double> getNotas() {
        return Collections.unmodifiableList(notas);
    }


}
