import java.util.Scanner;

public class Examen {
    public static void main(String[] args) {

        String[] mosaicos = { " . ", "[#]", "~~~", "^Y^" };
        String[] materiales = { "suelo", "pared", "agua", "árbol" };

        int filas = 15;
        int columnas = 30;

        int filaCursor = 7;
        int columnaCursor = 15;

        for (int fila = 0; fila < filas; fila++) {
            for (int columna = 0; columna < columnas; columna++) {
                if (fila == filaCursor && columna == columnaCursor) {
                    System.out.print("<0>");
                } else {
                    System.out.print(mosaicos[0]);
                }
            }
            System.out.println();
        }

        int[] cantidades = new int[mosaicos.length];
        cantidades[0] = filas * columnas;

        System.out.println("Material elegido: " + materiales[0]);
        System.out.print("Casillas: ");
        for (int i = 0; i < materiales.length; i++) {
            if (i > 0) {
                System.out.print(" | ");
            }
            System.out.print(materiales[i] + ": " + cantidades[i]);
        }
        System.out.println();

    }

    static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
