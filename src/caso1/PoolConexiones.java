package caso1;

import java.util.ArrayList;

public class PoolConexiones {

    private ArrayList<ConexionBD> conexiones;
    private final int MAXIMO = 3;

    public PoolConexiones() {

        conexiones = new ArrayList<>();


        for (int i = 1; i <= MAXIMO; i++) {
            conexiones.add(new ConexionBD(i));
        }
    }

    public ConexionBD obtenerConexion() {

        for (ConexionBD conexion : conexiones) {

            if (conexion.estaDisponible()) {
                conexion.abrir();
                return conexion;
            }
        }

        System.out.println("No hay conexiones disponibles");
        return null;
    }

    public void liberarConexion(ConexionBD conexion) {

        if (conexion != null) {
            conexion.cerrar();
        }
    }
}