/**
 * Colaborador que cobra por horas trabajadas (horas x tarifa).
 * Equivale a "EmpleadoPorHoras" (reto de andamiaje).
 */
public class ColaboradorPorTurno extends Colaborador {
    private double horasTrabajadas;
    private double tarifaPorHora;

    public ColaboradorPorTurno(String nombre, double horas, double tarifa) {
        super(nombre);
        this.horasTrabajadas = horas;
        this.tarifaPorHora = tarifa;
    }

    @Override
    public double calcularSalario() {
        return horasTrabajadas * tarifaPorHora;
    }
}
