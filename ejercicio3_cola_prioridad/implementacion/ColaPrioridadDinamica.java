package ejercicio3_cola_prioridad.implementacion;

import ejercicio3_cola_prioridad.interfaces.ColaPrioridadTDA;

public class ColaPrioridadDinamica implements ColaPrioridadTDA {

    private Node frente;

    @Override
    public void InicializarColaPrioridad() {
        frente = null;
    }

    @Override
    public void AcolarPrioridad(int numero, int prioridad) {
        Node nuevo = new Node(numero, prioridad, null);

        if (frente == null || prioridad > frente.getPrioridad()) {
            nuevo.setNext(frente);
            frente = nuevo;
        } else {
            Node curr = frente;
            while (curr.getNext() != null && curr.getNext().getPrioridad() >= prioridad) {
                curr = curr.getNext();
            }
            nuevo.setNext(curr.getNext());
            curr.setNext(nuevo);
        }
    }

    @Override
    public void Desacolar() {
        if (!ColaVacia()) {
            frente = frente.getNext();
        }
    }

    @Override
    public boolean ColaVacia() {
        return frente == null;
    }

    @Override
    public int Primero() {
        return frente.getDato();
    }

    @Override
    public int Prioridad() {
        return frente.getPrioridad();
    }
}
