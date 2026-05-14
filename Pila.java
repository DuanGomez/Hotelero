public class Pila {
    private Nodo cima;
    private int cant;

    public Pila() {
        cima = null;
        cant = 0;
    }

    // Agrega en la cima
    public void apilar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cima;
        cima = nuevo;
        cant++;
    }

    // Saca de la cima
    public Object desapilar() {
        if (estaVacia()) return null;
        Object dato = cima.dato;
        cima = cima.siguiente;
        cant--;
        return dato;
    }

    public Object verCima() {
        if (estaVacia()) return null;
        return cima.dato;
    }

    public boolean estaVacia() {
        return cima == null;
    }

    public int getCantidad() {
        return cant;
    }
}
