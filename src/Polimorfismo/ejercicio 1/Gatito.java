public class Gatito extends Animales {
    public Gatito(String nombre) { super(nombre); }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + ": Miau!");
    }
}