/**
 * Colaborador que cobra por proyectos entregados.
 * Equivale a "EmpleadoFreelance".
 */
public class ColaboradorContratista extends Colaborador {
    private int proyectos;
    private double pagoPorProyecto;

    public ColaboradorContratista(String nombre, int proyectos, double pago) {
        super(nombre);
        this.proyectos = proyectos;
        this.pagoPorProyecto = pago;
    }

    @Override
    public double calcularSalario() {
        return proyectos * pagoPorProyecto;
    }
}
