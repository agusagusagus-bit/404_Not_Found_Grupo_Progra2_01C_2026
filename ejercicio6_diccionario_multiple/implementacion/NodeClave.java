package ejercicio6_diccionario_multiple.implementacion;

public class NodeClave {

    private int clave;
    private NodeValor primero;
    private NodeClave next;

    public NodeClave(int clave, NodeValor primero, NodeClave next) {
        this.clave = clave;
        this.primero = primero;
        this.next = next;
    }

    public int getClave() {
        return clave;
    }

    public void setClave(int clave) {
        this.clave = clave;
    }

    public NodeValor getPrimero() {
        return primero;
    }

    public void setPrimero(NodeValor primero) {
        this.primero = primero;
    }

    public NodeClave getNext() {
        return next;
    }

    public void setNext(NodeClave next) {
        this.next = next;
    }
}
