package View;

import java.util.ArrayList;

import Model.Paciente;

public class PacienteViewWeb {
    public static void exibir(ArrayList<Paciente> pacientes) {

        for (Paciente paciente : pacientes) {
            System.out.println("<p>" + paciente.nome + "</p>");
        }
    }
}
