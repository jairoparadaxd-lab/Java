public class Trigono extends FormaGeometrica {
    private double base, altura;

    public Trigono(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    @Override
    public String getNombre() {
        return "Trigono";
    }
}
