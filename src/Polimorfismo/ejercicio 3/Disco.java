public class Disco extends FormaGeometrica {
    private double radio;

    public Disco(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public String getNombre() {
        return "Disco";
    }
}
