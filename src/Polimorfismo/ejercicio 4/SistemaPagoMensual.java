/**
 * Clase principal. Equivale a "MainNomina".
 * El bucle NO se modifica al agregar nuevos tipos de colaborador:
 * eso es polimorfismo.
 */
public class SistemaPagoMensual {
    public static void main(String[] args) {
        Colaborador[] equipo = {
            new ColaboradorFijo("Ana", 2500000),
            new ColaboradorFijo("Luis", 3100000),
            new ColaboradorContratista("Sofia", 4, 800000),
            new ColaboradorContratista("Carlos", 2, 1200000),
            // Nuevos colaboradores por turno (sin tocar el bucle)
            new ColaboradorPorTurno("Marta", 80, 25000),
            new ColaboradorPorTurno("Jorge", 120, 18000)
        };

        double totalPago = 0;
        for (Colaborador c : equipo) {
            double pago = c.calcularSalario();
            System.out.printf("%s: $%,.0f%n", c.getNombre(), pago);
            totalPago += pago;
        }
        System.out.printf("TOTAL PAGO MENSUAL: $%,.0f%n", totalPago);
    }
}
