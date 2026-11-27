/**
 * Reserva de hotel.
 * Precio = noches x precioPorNoche
 */
public class ReservaHotel extends Reserva {
    private int noches;
    private double precioPorNoche;

    public ReservaHotel(String codigo, String cliente, int noches, double precioPorNoche) {
        super(codigo, cliente);
        this.noches = noches;
        this.precioPorNoche = precioPorNoche;
    }

    @Override
    public double calcularPrecio() {
        return noches * precioPorNoche;
    }

    public int getNoches() { return noches; }
    public double getPrecioPorNoche() { return precioPorNoche; }

    @Override
    public String toString() {
        return "Hotel [" + codigo + "] - " + cliente + " - " + noches + " noche(s)";
    }
}
