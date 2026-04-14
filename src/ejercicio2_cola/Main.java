package ejercicio2_cola;

import ejercicio2_cola.implementacion.ColaDinamica;
import ejercicio2_cola.interfaces.ColaTDA;

public class Main {

    public static void main(String[] args) {
        ColaTDA impresora = new ColaDinamica();
        impresora.InicializarCola();

        impresora.Acolar(1);
        impresora.Acolar(2);
        impresora.Acolar(3);
        impresora.Acolar(4);
        impresora.Acolar(5);

        System.out.println("Orden de impresion de los archivos:");
        int orden = 1;
        while (!impresora.ColaVacia()) {
            System.out.println(orden + ". Archivo #" + impresora.Primero());
            impresora.Desacolar();
            orden++;
        }
    }
}
