package caso2;

public class Main {

    public static void main(String[] args) {

        System.out.println("===== REPORTE 1 =====");

        Reporte reporte1 = new ReporteBase();

        reporte1.generar();

        System.out.println(reporte1.getDescripcion());


        System.out.println("\n===== REPORTE 2 =====");

        Reporte reporte2 =
                new SeccionTotales(
                        new ReporteBase()
                );

        reporte2.generar();

        System.out.println(reporte2.getDescripcion());


        System.out.println("\n===== REPORTE 3 =====");

        Reporte reporte3 =
                new SeccionGrafico(
                        new SeccionTotales(
                                new ReporteBase()
                        )
                );

        reporte3.generar();

        System.out.println(reporte3.getDescripcion());


        System.out.println("\n===== REPORTE 4 =====");

        Reporte reporte4 =
                new SeccionEnvios(
                        new SeccionGrafico(
                                new SeccionTotales(
                                        new ReporteBase()
                                )
                        )
                );

        reporte4.generar();

        System.out.println(reporte4.getDescripcion());
    }
}