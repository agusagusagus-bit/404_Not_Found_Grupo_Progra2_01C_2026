package ejercicio5_diccionario_simple;

import ejercicio5_diccionario_simple.implementacion.DiccionarioSimpleDinamico;
import ejercicio5_diccionario_simple.interfaces.DiccionarioSimpleTDA;

public class Main {

    public static void main(String[] args) {
        DiccionarioSimpleTDA agenda = new DiccionarioSimpleDinamico();
        agenda.InicializarDiccionario();

        System.out.println("=== Agenda de Contactos ===");
        System.out.println("Contacto 1: Juan  | Telefono: 1133445566");
        System.out.println("Contacto 2: Maria | Telefono: 1155667788");
        System.out.println("Contacto 3: Pedro | Telefono: 1177889900");
        System.out.println();

        agenda.Agregar(1, 1111111111);
        agenda.Agregar(2, 1122222222);
        agenda.Agregar(3, 1133333333);

        System.out.println("Buscar telefono de Juan  (ID 1): " + agenda.Recuperar(1));
        System.out.println("Buscar telefono de Maria (ID 2): " + agenda.Recuperar(2));
        System.out.println("Buscar telefono de Pedro (ID 3): " + agenda.Recuperar(3));
        System.out.println();

        agenda.Agregar(2, 1199999999);
        System.out.println("Maria cambio de numero:");
        System.out.println("Nuevo telefono de Maria (ID 2): " + agenda.Recuperar(2));
        System.out.println();

        agenda.Eliminar(3);
        System.out.println("Pedro eliminado de la agenda.");
        System.out.println("Contactos restantes:");
        int[] claves = agenda.Claves();
        for (int i = 0; i < claves.length; i++) {
            System.out.println("  Contacto ID " + claves[i] + " - Telefono: " + agenda.Recuperar(claves[i]));
        }
    }
}