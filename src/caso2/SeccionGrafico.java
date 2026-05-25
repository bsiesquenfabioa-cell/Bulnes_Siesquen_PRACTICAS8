package caso2;

public class SeccionGrafico extends DecoradorReporte {

    public SeccionGrafico(Reporte reporte) {
        super(reporte);
    }

    @Override
    public void generar() {

        super.generar();

        System.out.println("Incluye grafico de barras");
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " + Grafico";
    }
}