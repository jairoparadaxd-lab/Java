public class Cuadrilongo extends FormaGeometrica {
    private double ancho, alto;

    public Cuadrilongo(double ancho, double alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    @Override
    public double calcularArea() {
        return ancho * alto;
    }

    @Override
    public String getNombre() {
        return "Cuadrilongo";
    }
}
