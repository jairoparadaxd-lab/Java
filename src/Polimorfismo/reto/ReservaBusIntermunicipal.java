/**
 * Reserva de bus intermunicipal en Colombia.
 * Precio fijo por ruta (origen-destino).
 */
public class ReservaBusIntermunicipal extends Reserva {
    private String origen;
    private String destino;
    private double precioFijo;

    public ReservaBusIntermunicipal(String codigo, String cliente, String origen,
                                    String destino, double precioFijo) {
        super(codigo, cliente);
        this.origen = origen;
        this.destino = destino;
        this.precioFijo = precioFijo;
    }

    @Override
    public double calcularPrecio() {
        return precioFijo;
    }

    public String getOrigen() { return origen; }
    public String getDestino() { return destino; }

    @Override
    public String toString() {
        return "Bus [" + codigo + "] - " + cliente + " - " + origen + " -> " + destino;
    }
}
