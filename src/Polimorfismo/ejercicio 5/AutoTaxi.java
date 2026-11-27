public class AutoTaxi extends MedioTransporte {

    public AutoTaxi(String placa) { super(placa); }

    @Override
    public void mover() {
        System.out.println("AutoTaxi " + placa +
                           " transporta a 1 pasajero por la ciudad.");
    }
}
