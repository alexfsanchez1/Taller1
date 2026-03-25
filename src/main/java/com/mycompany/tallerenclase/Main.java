package com.mycompany.tallerenclase;

import java.util.Scanner;

/**
 *
 * @author alexsanchez
 */
public class Main {

    public static void main(String[] args) {

        // Probar getVeces
        Secuencia<Integer> s1 = new Secuencia<>(6);
        Secuencia<Integer> s2 = new Secuencia<>(2);
       

        int[] datos1 = {1, 2, 1, 2, 1, 2};
        for (int x : datos1) {           
            s1.add(x);          
        }
        System.out.print("s1: ");
        for (int i = 0; i < s1.size(); i++) {
        System.out.print(s1.get(i) + " ");
        }
        System.out.println(); // salto de línea
        s2.add(1);
        s2.add(2);
        
        System.out.print("s2: ");
        for (int i = 0; i < s2.size(); i++) {
        System.out.print(s2.get(i) + " ");
        }
        System.out.println();
       
        System.out.println("s2[1]: "+ s2.get(0)+"\n"+"s2[1]:"+s2.get(1));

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
