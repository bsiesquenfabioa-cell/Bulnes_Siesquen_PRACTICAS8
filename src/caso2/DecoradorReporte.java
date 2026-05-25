package caso2;

public abstract class DecoradorReporte implements Reporte {

    protected Reporte reporte;

    public DecoradorReporte(Reporte reporte) {
        this.reporte = reporte;
    }

    @Override
    public void generar() {
        reporte.generar();
    }

    @Override
    public String getDescripcion() {
        return reporte.getDescripcion();
    }
}