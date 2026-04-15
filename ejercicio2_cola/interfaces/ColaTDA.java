package ejercicio2_cola.interfaces;

public interface ColaTDA {
    void InicializarCola();
    void Acolar(int x);
    void Desacolar();
    int Primero();
    boolean ColaVacia();
}
