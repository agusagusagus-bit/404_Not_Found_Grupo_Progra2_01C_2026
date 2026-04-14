package ejercicio4_conjunto;

import ejercicio4_conjunto.implementacion.ConjuntoDinamico;
import ejercicio4_conjunto.interfaces.ConjuntoTDA;

public class Main {

    public static void main(String[] args) {
        ConjuntoTDA padron = new ConjuntoDinamico();
        padron.InicializarConjunto();

        padron.Agregar(11111);
        padron.Agregar(22222);
        padron.Agregar(33333);

        System.out.println("Intento de voto - DNI 11111: " + (padron.Pertenece(11111) ? "Habilitado" : "No habilitado"));
        System.out.println("Intento de voto - DNI 99999: " + (padron.Pertenece(99999) ? "Habilitado" : "No habilitado"));

        ConjuntoTDA yaVotaron = new ConjuntoDinamico();
        yaVotaron.InicializarConjunto();

        int[] intentos = {11111, 22222, 11111};

        for (int dni : intentos) {
            if (padron.Pertenece(dni) && !yaVotaron.Pertenece(dni)) {
                yaVotaron.Agregar(dni);
                System.out.println("DNI " + dni + " voto correctamente.");
            } else if (yaVotaron.Pertenece(dni)) {
                System.out.println("DNI " + dni + " intento votar dos veces. Rechazado.");
            } else {
                System.out.println("DNI " + dni + " no figura en el padron.");
            }
        }
    }
}
