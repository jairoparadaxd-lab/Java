public class MedioTransporte {
    protected String placa;

    public MedioTransporte(String placa) {
        this.placa = placa;
    }

    public void mover() {
        System.out.println("El medio de transporte " + placa + " se mueve.");
    }

    public String getPlaca() { return placa; }
}
