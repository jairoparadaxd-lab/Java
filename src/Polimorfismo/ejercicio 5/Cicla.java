public class Cicla extends MedioTransporte {

    public Cicla(String placa) { super(placa); }

    @Override
    public void mover() {
        System.out.println("Cicla " + placa +
                           " es pedaleada a 20 km/h.");
    }
}
