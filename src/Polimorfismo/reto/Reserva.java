/**
 * Clase padre: atributos y comportamiento comunes a todas las reservas.
 */
public class Reserva {
    protected String codigo;
    protected String cliente;

    public Reserva(String codigo, String cliente) {
        this.codigo = codigo;
        this.cliente = cliente;
    }

    // Método que las hijas sobrescriben (polimorfismo)
    public double calcularPrecio() {
        return 0;
    }

    public String getCodigo() { return codigo; }
    public String getCliente() { return cliente; }

    @Override
    public String toString() {
        return "Reserva [" + codigo + "] - Cliente: " + cliente;
    }
}
