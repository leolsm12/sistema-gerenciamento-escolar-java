package fsa.eng.Poo.model;

public class FuncionarioAdministrativo extends Pessoa{
    private String cargo;

    public FuncionarioAdministrativo(int id, String nome, String email, double salario, String cargo) {
        super(id, nome, email );
        this.cargo = cargo;
    }
    @Override
    public String exibirPerfil() {
        return "[ADMINISTRATIVO] " + super.apresentar() + " | Cargo: " + this.cargo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        if (cargo == null || cargo.isBlank()) {
            throw new IllegalArgumentException("O cargo não pode ser vazio.");
        }
        this.cargo = cargo;
    }
}
