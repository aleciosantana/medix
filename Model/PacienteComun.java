package Model;

public class PacienteComun extends Paciente implements Consulta {

    public PacienteComun(String nome) {
        super(nome);
    }

    @Override
    public void consultar() {
        System.out.println("consulta comun");
    }
}
