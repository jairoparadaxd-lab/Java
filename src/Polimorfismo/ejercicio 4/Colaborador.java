/**
 * Clase base (padre) de todos los tipos de colaboradores.
 * Equivale a la clase "Empleado" del ejercicio original.
 */
public class Colaborador {
    protected String nombre;

    public Colaborador(String nombre) {
        this.nombre = nombre;
    }

    // Cada clase hija sobrescribe este método con su propia forma de pago
    public double calcularSalario() {
        return 0;
    }

    public String getNombre() {
        return nombre;
    }
}
