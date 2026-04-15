package ejercicio4_conjunto.implementacion;

import ejercicio4_conjunto.interfaces.ConjuntoTDA;

public class ConjuntoDinamico implements ConjuntoTDA {

    private Node cabeza;

    @Override
    public void InicializarConjunto() {
        cabeza = null;
    }

    @Override
    public void Agregar(int x) {
        if (!Pertenece(x)) {
            cabeza = new Node(x, cabeza);
        }
    }

    @Override
    public void Sacar(int x) {
        Node curr = cabeza;
        Node prev = null;

        while (curr != null && curr.getData() != x) {
            prev = curr;
            curr = curr.getNext();
        }

        if (curr != null) {
            if (prev == null) {
                cabeza = curr.getNext();
            } else {
                prev.setNext(curr.getNext());
            }
        }
    }

    @Override
    public boolean ConjuntoVacio() {
        return cabeza == null;
    }

    @Override
    public boolean Pertenece(int x) {
        Node curr = cabeza;
        while (curr != null) {
            if (curr.getData() == x) {
                return true;
            }
            curr = curr.getNext();
        }
        return false;
    }

    @Override
    public int Elegir() {
        return cabeza.getData();
    }
}
