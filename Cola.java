public class Cola {
    private Nodo frente;
    private Nodo ultimo;
    private int cant;

    public Cola() {
        frente = null;
        ultimo = null;
        cant = 0;
    }

    // Agrega al final
    public void encolar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (ultimo == null) {
            frente = nuevo;
            ultimo = nuevo;
        } else {
            ultimo.siguiente = nuevo;
            ultimo = nuevo;
        }
        cant++;
    }

    // Saca del frente
    public Object desencolar() {
        if (estaVacia()){
            return null;
        }
        Object dato = frente.dato;
        frente = frente.siguiente;
        if (frente == null){
            ultimo = null;
        }
        cant--;
        return dato;
    }

    public Object verFrente() {
        if (estaVacia()){
            return null;
        }
        return frente.dato;
    }

    public boolean estaVacia() {
        return frente == null;
    }

    public int getCantidad() {
        return cant;
    }
}
