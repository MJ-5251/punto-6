import java.util.Scanner;

public class metodos {

    public datos[][] llenarMatriz(datos[][] m) {
        Scanner sc = new Scanner(System.in);
            
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    datos o = new datos();
                        System.out.println("Ingrese el nombre del producto: ");
                        o.setNombre(sc.next());

                        System.out.println("Ingrese el precio del producto: ");
                        o.setPrecio(sc.nextDouble());

                        System.out.println("Ingrese la disponibilidad del producto (true/false): ");
                        o.setDisponibilidad(sc.nextBoolean());

                        m[i][j] = o;
                }
            }
        return m;
    }

    public void filtrar(datos[][] m) {
        int t = 0;
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    if (m[i][j].isDisponibilidad()) {
                        t = t + 1;
                    }
                }
            }

        datos[][] d = new datos[1][t];
        int v = 0;
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    if (m[i][j].isDisponibilidad()) {
                        d[0][v] = m[i][j];
                        v = v + 1;
                    }
                }
            }

        imprimirMatriz(d);
    }

    public void imprimirMatriz(datos[][] m) {
        System.out.println("Productos disponibles:");
            for (int i = 0; i < m.length; i++) {
                for (int j = 0; j < m[i].length; j++) {
                    if (m[i][j] != null) {
                        System.out.println("Nombre: " + m[i][j].getNombre() + " Precio: " + m[i][j].getPrecio());
                    }
                }
            }
            System.out.println("-----------------------------");
    }
}