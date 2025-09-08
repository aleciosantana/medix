package Controller;

import java.util.ArrayList;

import Model.Consulta;
import Model.Paciente;
import Model.PacienteComun;
import Model.PacienteEspecial;
import View.PacienteView;
import View.PacienteViewWeb;

public class PacienteController {
    
    public static void listar() {
        ArrayList<Paciente> pacientes = new ArrayList<>();

        pacientes.add(new PacienteComun("Clara"));
        pacientes.add(new PacienteEspecial("Lara"));
        pacientes.add(new PacienteEspecial("Gabriel"));
        pacientes.add(new PacienteEspecial("Lucas"));


        PacienteViewWeb.exibir(pacientes);
    }
}
