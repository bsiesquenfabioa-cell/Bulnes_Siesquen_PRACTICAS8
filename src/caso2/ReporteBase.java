package caso2;

public class ReporteBase implements Reporte {

    @Override
    public void generar() {

        System.out.println("===== REPORTE BASE =====");

        System.out.println("Venta 1: Laptop - S/3500");
        System.out.println("Venta 2: Mouse - S/50");
        System.out.println("Venta 3: Teclado - S/200");
    }

    @Override
    public String getDescripcion() {
        return "Reporte Base";
    }
}