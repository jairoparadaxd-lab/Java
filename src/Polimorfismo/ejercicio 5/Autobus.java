public class Autobus extends MedioTransporte {

    public Autobus(String placa) { super(placa); }

    @Override
    public void mover() {
        System.out.println("Autobus " + placa +
                           " avanza con 40 pasajeros a 60 km/h.");
    }

    // Metodo propio de Autobus (no lo tienen los otros)
    public void abrirPuertas() {
        System.out.println("Autobus " + placa + ": puertas abiertas.");
    }
}
