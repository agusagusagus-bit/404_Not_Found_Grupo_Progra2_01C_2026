package ejercicio1_pila;

import ejercicio1_pila.implementacion.PilaDinamica;
import ejercicio1_pila.interfaces.PilaTDA;

public class Main {

    public static void main(String[] args) {
        String palabra = "ALGORITMOS";

        PilaTDA pila = new PilaDinamica();
        pila.InicializarPila();

        System.out.println("Palabra original: " + palabra);

        for (int i = 0; i < palabra.length(); i++) {
            pila.Apilar(palabra.charAt(i));
        }

        System.out.print("Palabra revertida: ");
        while (!pila.PilaVacia()) {
            System.out.print((char) pila.Tope());
            pila.Desapilar();
        }
        System.out.println();
    }
}