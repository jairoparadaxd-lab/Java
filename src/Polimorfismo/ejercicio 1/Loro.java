public class Loro extends Animales {
    public Loro(String nombre) { super(nombre); }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + ": Hola, hola!");
    }
}