package View;

import java.util.ArrayList;

import Model.Paciente;

public class PacienteView {
    public static void exibir(ArrayList<Paciente> pacientes) {

        for (Paciente paciente : pacientes) {
            System.out.println("%%%%%" + paciente.nome);
        }
    }
}
