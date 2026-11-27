/**
 * Colaborador con salario mensual fijo.
 * Equivale a "EmpleadoTiempoCompleto".
 */
public class ColaboradorFijo extends Colaborador {
    private double salarioMensual;

    public ColaboradorFijo(String nombre, double salario) {
        super(nombre);
        this.salarioMensual = salario;
    }

    @Override
    public double calcularSalario() {
        return salarioMensual;
    }
}
