package ejercicio6_diccionario_multiple;

import ejercicio6_diccionario_multiple.implementacion.DiccionarioMultipleDinamico;
import ejercicio6_diccionario_multiple.interfaces.DiccionarioMultipleTDA;

public class Main {

    public static void main(String[] args) {
        DiccionarioMultipleTDA indice = new DiccionarioMultipleDinamico();
        indice.InicializarDiccionario();

        indice.Agregar(1, 12);
        indice.Agregar(1, 45);
        indice.Agregar(1, 88);
        indice.Agregar(2, 5);
        indice.Agregar(2, 30);
        indice.Agregar(3, 77);

        System.out.println("Paginas donde aparece la palabra ID 1 (Recursion):");
        int[] paginasRecursion = indice.Recuperar(1);
        for (int i = 0; i < paginasRecursion.length; i++) {
            System.out.println("  Pagina " + paginasRecursion[i]);
        }

        System.out.println("Paginas donde aparece la palabra ID 2 (Pila):");
        int[] paginasPila = indice.Recuperar(2);
        for (int i = 0; i < paginasPila.length; i++) {
            System.out.println("  Pagina " + paginasPila[i]);
        }

        indice.EliminarValor(1, 45);
        System.out.println("Paginas de ID 1 luego de eliminar pagina 45:");
        int[] actualizadas = indice.Recuperar(1);
        for (int i = 0; i < actualizadas.length; i++) {
            System.out.println("  Pagina " + actualizadas[i]);
        }

        indice.Eliminar(3);
        System.out.println("Claves luego de eliminar la palabra ID 3:");
        int[] claves = indice.Claves();
        for (int i = 0; i < claves.length; i++) {
            System.out.println("  Palabra ID: " + claves[i]);
        }
    }
}
