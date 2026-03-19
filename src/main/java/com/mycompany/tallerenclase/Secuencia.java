package com.mycompany.tallerenclase;

class Secuencia<T> {
    private T[] datos;
    private int size;

    
    public Secuencia(int capacidad) {
        datos = (T[]) new Object[capacidad];
        size = 0;
    }

    public void add(T elemento) {
        if (size >= datos.length) {
            throw new IllegalStateException("Secuencia llena: no se pueden agregar más elementos");
        }
        datos[size++] = elemento;
    }

    public T get(int i) {
        if (i < 0 || i >= size) {
            throw new IndexOutOfBoundsException("Índice fuera de rango: " + i);
        }
        return datos[i];
    }

    public int size() {
        return size;
    }

    // 1️⃣ Contar cuántas veces aparece s2 en this
    public int getVeces(Secuencia<T> s2) {
        if (s2 == null || s2.size() == 0 || s2.size() > this.size) {
            return 0;
        }

        int contador = 0;

        for (int i = 0; i <= this.size - s2.size(); i++) {
            boolean coincide = true;

            for (int j = 0; j < s2.size(); j++) {
                T elemThis = this.datos[i + j];
                T elemS2 = s2.get(j);

                if (elemThis == null) {
                    if (elemS2 != null) {
                        coincide = false;
                        break;
                    }
                } else if (!elemThis.equals(elemS2)) {
                    coincide = false;
                    break;
                }
            }

            if (coincide) {
                contador++;
            }
        }

        return contador;
    }

    // 2️⃣ Crear matriz n x n
    // Se devuelve Object[][] para evitar ClassCastException con genéricos
    public Object[][] getMatriz(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n debe ser positivo");
        }
        if (this.size != n * n) {
            throw new IllegalArgumentException("El tamaño de la secuencia debe ser n*n");
        }

        Object[][] matriz = new Object[n][n];

        int k = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matriz[i][j] = datos[k++];
            }
        }

        return matriz;
    }
}
