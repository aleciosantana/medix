package Model;

public class PacienteEstatal extends Paciente implements Consulta {

    public PacienteEstatal(String nome) {
        super(nome);
    }

    @Override
    public void consultar() {
        System.out.println("Consultar: PacienteEstatal");
    }

}
