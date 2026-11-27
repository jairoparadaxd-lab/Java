public class MotoTransporte extends MedioTransporte {

    public MotoTransporte(String placa) { super(placa); }

    @Override
    public void mover() {
        System.out.println("MotoTransporte " + placa +
                           " se desplaza esquivando el trafico a 50 km/h.");
    }

    // Metodo propio de MotoTransporte (no lo tienen los otros)
    public void recogerPasajero() {
        System.out.println("MotoTransporte " + placa +
                           ": pasajero recogido y casco entregado.");
    }
}
