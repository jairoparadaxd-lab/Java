public class Animales {
    protected String nombre;
    protected int edad;

    public Animales(String nombre) {
        this(nombre, 0);
    }

    public Animales(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void hacerSonido() {
        System.out.println(nombre + " hace un sonido");
    }
}
