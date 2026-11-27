/**
 * Reserva de vuelo (nacional o internacional).
 * Precio = distancia x 500 + 150.000
 */
public class ReservaVuelo extends Reserva {
    private boolean internacional;
    private double distanciaKm;

    public ReservaVuelo(String codigo, String cliente, boolean internacional, double distanciaKm) {
        super(codigo, cliente);
        this.internacional = internacional;
        this.distanciaKm = distanciaKm;
    }

    @Override
    public double calcularPrecio() {
        return distanciaKm * 500 + 150000;
    }

    // Método propio: solo existe en ReservaVuelo
    public boolean esInternacional() {
        return internacional;
    }

    public double getDistanciaKm() { return distanciaKm; }

    @Override
    public String toString() {
        return "Vuelo [" + codigo + "] - " + cliente + " - " + distanciaKm + " km";
    }
}
