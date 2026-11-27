public class Cuadro extends FormaGeometrica {
    private double lado;

    public Cuadro(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public String getNombre() {
        return "Cuadro";
    }
}
