package caso2;

public class SeccionEnvios extends DecoradorReporte {

    public SeccionEnvios(Reporte reporte) {
        super(reporte);
    }

    @Override
    public void generar() {

        super.generar();

        System.out.println("Envios:");
        System.out.println("- Lima");
        System.out.println("- Chiclayo");
        System.out.println("- Trujillo");
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " + Envios";
    }
}