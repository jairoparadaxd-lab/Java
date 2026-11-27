public class Perrito extends Animales {
    public Perrito(String nombre) { super(nombre); }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + ": Guau guau!");
    }
}