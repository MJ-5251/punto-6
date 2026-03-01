import java.util.Scanner;

public class principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        metodos o = new metodos();

        System.out.println("Ingrese las filas de la matriz: ");
        int f = sc.nextInt();

        System.out.println("Ingrese las columnas de la matriz: ");
        int c = sc.nextInt();

        datos[][] m = new datos[f][c];

        m = o.llenarMatriz(m);
        o.filtrar(m);
    }
}