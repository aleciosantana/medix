package Model;

public class PacienteEspecial extends Paciente implements Consulta {

    public PacienteEspecial(String nome) {
        super(nome);
    }

    @Override
    public void consultar() {
        System.out.println("Consulta: Paciente especial com desconto");
    }

    public void bar() {}
}
