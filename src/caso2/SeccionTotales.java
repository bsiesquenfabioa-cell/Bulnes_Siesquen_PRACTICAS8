package caso2;

public class SeccionTotales extends DecoradorReporte {

    public SeccionTotales(Reporte reporte) {
        super(reporte);
    }

    @Override
    public void generar() {

        super.generar();

        System.out.println("TOTAL VENTAS: S/3750");
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " + Totales";
    }
}