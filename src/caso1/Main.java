package caso1;

public class Main {

    public static void main(String[] args) {

        PoolConexiones pool = new PoolConexiones();

        System.out.println("=== SOLICITANDO CONEXIONES ===");

        ConexionBD c1 = pool.obtenerConexion();
        ConexionBD c2 = pool.obtenerConexion();
        ConexionBD c3 = pool.obtenerConexion();


        ConexionBD c4 = pool.obtenerConexion();

        System.out.println("\n=== LIBERANDO CONEXIONES ===");

        pool.liberarConexion(c2);
        pool.liberarConexion(c1);

        System.out.println("\n=== REUTILIZANDO CONEXIONES ===");

        ConexionBD c5 = pool.obtenerConexion();
        ConexionBD c6 = pool.obtenerConexion();

        System.out.println("\n=== FIN DEL PROGRAMA ===");
    }
}