public class MainCoro {
    public static void main(String[] args) {
        Animales[] animales = {
                new Perrito("Firulais"),
                new Gatito("Michi"),
                new Vaca("Lola"),
                new Loro("Rio"),
                new Loro("Pepe")
        };

        for (Animales a : animales) {
            a.hacerSonido();
        }
    }
}