package fsa.eng.Poo.model;

public class Professor extends Pessoa {
    private String titulacao;
    private Double salarioBase;

    public Professor(int id, String nome, String email, String titulacao, Double salarioBase) {
        super(id, nome, email);
        this.titulacao = titulacao;
        this.salarioBase = salarioBase;
    }

    @Override
    public String exibirPerfil() {
        return "[PROFESSOR] " + super.apresentar()
                + String.format(" | Titulação: %s | Salário Base: R$ %.2f", this.titulacao, this.salarioBase);
    }

    public String getTitulacao() {
        return titulacao;
    }

    public void setTitulacao(String titulacao) {
        if (titulacao == null || titulacao.isBlank()) {
            throw new IllegalArgumentException("A titulação não pode ser vazia.");
        }
        this.titulacao = titulacao;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        if (salarioBase < 0.0) {
            throw new IllegalArgumentException("O salário base não pode ser negativo.");
        }
        this.salarioBase = salarioBase;
    }
}
