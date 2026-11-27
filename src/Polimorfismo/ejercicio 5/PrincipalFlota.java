public class PrincipalFlota {
    public static void main(String[] args) {

        MedioTransporte[] flota = {
            new Autobus("BUS-001"),
            new AutoTaxi("TAX-555"),
            new Cicla("BIC-777"),
            new Autobus("BUS-002"),
            new MotoTransporte("MOT-101"),
            new MotoTransporte("MOT-202")
        };

        // Polimorfismo: cada uno responde a su manera
        for (MedioTransporte m : flota) {
            m.mover();

            // instanceof + casting para acceder a metodos propios
            if (m instanceof Autobus) {
                Autobus a = (Autobus) m;
                a.abrirPuertas();
            }

            if (m instanceof MotoTransporte) {
                MotoTransporte mt = (MotoTransporte) m;
                mt.recogerPasajero();
            }
        }
    }
}
