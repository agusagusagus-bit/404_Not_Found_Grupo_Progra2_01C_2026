package ejercicio2_cola.implementacion;

import ejercicio2_cola.interfaces.ColaTDA;

public class ColaDinamica implements ColaTDA {

    private Node frente;
    private Node fondo;

    @Override
    public void InicializarCola() {
        frente = null;
        fondo = null;
    }

    @Override
    public void Acolar(int x) {
        Node node = new Node(x, null);
        if (ColaVacia()) {
            frente = node;
        } else {
            fondo.setNext(node);
        }
        fondo = node;
    }

    @Override
    public void Desacolar() {
        if (!ColaVacia()) {
            frente = frente.getNext();
            if (frente == null) {
                fondo = null;
            }
        }
    }

    @Override
    public int Primero() {
        return frente.getData();
    }

    @Override
    public boolean ColaVacia() {
        return frente == null;
    }
}
