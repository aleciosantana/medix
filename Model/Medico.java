package Model;

public class Medico implements Consulta {

    @Override
    public void consultar() {
        System.out.println("Medico consulta com desconto");
    }
    
}
