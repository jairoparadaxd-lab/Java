public class CalculadoraAreas {

    // RETO EXTRA: devuelve la forma con mayor área
    public static FormaGeometrica encontrarMayorArea(FormaGeometrica[] formas) {
        FormaGeometrica mayor = formas[0];
        for (FormaGeometrica f : formas) {
            if (f.calcularArea() > mayor.calcularArea()) {
                mayor = f;
            }
        }
        return mayor;
    }

    public static void main(String[] args) {
        FormaGeometrica[] formas = {
            new Cuadro(4),
            new Disco(3),
            new Trigono(5, 6),
            new Cuadrilongo(2, 7),   // RETO: rectángulo 1
            new Cuadrilongo(3, 5)    // RETO: rectángulo 2
        };

        // El bucle NO cambia aunque se agreguen nuevas formas
        double areaTotal = 0;
        for (FormaGeometrica f : formas) {
            double area = f.calcularArea();
            System.out.printf("Area parcial (%s): %.2f%n", f.getNombre(), area);
            areaTotal += area;
        }
        System.out.printf("AREA TOTAL: %.2f%n", areaTotal);

        FormaGeometrica mayor = encontrarMayorArea(formas);
        System.out.printf("MAYOR AREA: %s con %.2f%n", mayor.getNombre(), mayor.calcularArea());
    }
}
