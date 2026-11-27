import java.text.NumberFormat;
import java.util.Locale;

/**
 * Programa principal: carrito con reservas de tipos mezclados.
 */
public class MainAgencia {
    public static void main(String[] args) {

        // Arreglo de tipo padre con objetos de distintas hijas (polimorfismo)
        Reserva[] carrito = new Reserva[6];

        carrito[0] = new ReservaVuelo("V001", "Ana Pérez", false, 700);       // Cúcuta - Bogotá
        carrito[1] = new ReservaHotel("H001", "Luis Gómez", 3, 180000);
        carrito[2] = new ReservaBusIntermunicipal("B001", "María Rojas", "Cúcuta", "Bucaramanga", 60000);
        carrito[3] = new ReservaVuelo("V002", "Carlos Díaz", true, 2300);     // Cúcuta - Panamá
        carrito[4] = new ReservaHotel("H002", "Sofía Ruiz", 2, 250000);
        carrito[5] = new ReservaBusIntermunicipal("B002", "Juan Torres", "Cúcuta", "Bogotá", 130000);

        NumberFormat moneda = NumberFormat.getCurrencyInstance(new Locale("es", "CO"));
        double total = 0;

        System.out.println("===== CARRITO DE RESERVAS - AGENCIA DE VIAJES CÚCUTA =====\n");

        for (int i = 0; i < carrito.length; i++) {
            Reserva r = carrito[i];
            double precio = r.calcularPrecio();   // cada objeto usa SU versión
            total += precio;

            System.out.println((i + 1) + ". " + r);
            System.out.println("   Precio: " + moneda.format(precio));

            // Diferenciar vuelo nacional/internacional con instanceof
            if (r instanceof ReservaVuelo) {
                ReservaVuelo vuelo = (ReservaVuelo) r;   // casting para acceder al método propio
                if (vuelo.esInternacional()) {
                    System.out.println("   Tipo de vuelo: INTERNACIONAL");
                } else {
                    System.out.println("   Tipo de vuelo: NACIONAL");
                }
            }
            System.out.println();
        }

        System.out.println("==========================================================");
        System.out.println("TOTAL DEL CARRITO: " + moneda.format(total));
    }
}
