package com.mycompany.tallerenclase;

/**
 *
 * @author alexsanchez
 */
public class Main {

    public static void main(String[] args) {

        // Probar getVeces
        Secuencia<Integer> s1 = new Secuencia<>(10);
        Secuencia<Integer> s2 = new Secuencia<>(2);

        int[] datos1 = {1, 2, 1, 2, 1, 2};
        for (int x : datos1) {
            s1.add(x);
        }

        s2.add(1);
        s2.add(2);

        System.out.println("Veces que aparece s2 en s1: " + s1.getVeces(s2));

        // Probar getMatriz
        Secuencia<Integer> s3 = new Secuencia<>(9);

        for (int i = 1; i <= 9; i++) {
            s3.add(i);
        }

        Object[][] matriz = s3.getMatriz(3);

        System.out.println("\nMatriz:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}
