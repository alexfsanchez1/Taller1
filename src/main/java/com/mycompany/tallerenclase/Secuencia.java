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
    // Método que cuenta cuántas veces aparece la secuencia s2 dentro de la secuencia actual (this)
    public int getVeces(Secuencia<T> s2) {

    // Validaciones iniciales:
    // - Si s2 es null → no existe
    // - Si s2 está vacía → no tiene sentido buscarla
    // - Si s2 es más grande que la secuencia actual → imposible que quepa
    if (s2 == null || s2.size() == 0 || s2.size() > this.size) {
        return 0; // en estos casos, no hay coincidencias
    }

    // Variable que contará cuántas veces aparece s2 en this
    int contador = 0;

    // Recorremos la secuencia principal (this)
    // Solo hasta donde todavía quepa s2 dentro de this
    for (int i = 0; i <= this.size - s2.size(); i++) {

        // Suponemos que desde esta posición sí coincide
        boolean coincide = true;

        // Recorremos la secuencia s2 para comparar elemento por elemento
        for (int j = 0; j < s2.size(); j++) {

            // Tomamos el elemento de la secuencia principal (this)
            // i = punto de inicio
            // j = desplazamiento dentro del bloque
            // i + j = posición actual que estamos comparando
            T elemThis = this.datos[i + j];

            // Tomamos el elemento correspondiente de s2
            T elemS2 = s2.get(j);

            // Caso especial: si el elemento de this es null
            if (elemThis == null) {

                // Si uno es null y el otro no → no coinciden
                if (elemS2 != null) {
                    coincide = false; // marcamos que no coincide
                    break;            // salimos del ciclo interno
                }

            } 
            // Si NO son null, comparamos normalmente usando equals
            else if (!elemThis.equals(elemS2)) {

                // Si son diferentes → no coincide
                coincide = false;

                break; // salimos del ciclo interno porque ya falló
            }
        }

        // Si después de comparar todos los elementos nunca falló
        if (coincide) {
            contador++; // encontramos una coincidencia completa
        }
    }

    // Devolvemos cuántas veces apareció s2 en this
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
