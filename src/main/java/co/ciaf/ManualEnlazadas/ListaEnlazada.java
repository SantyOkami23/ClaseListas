package co.ciaf.ManualEnlazadas;

class ListaEnlazada {
    Nodo cabeza; // primer nodo de la lista

    // Agregar un nodo al final
    public void agregar(int dato) {
        Nodo nuevo = new Nodo(dato);

        if (cabeza == null) {
            cabeza = nuevo;
            return;
        }

        Nodo actual = cabeza;
        while (actual.siguiente != null) {
            actual = actual.siguiente;
        }
        actual.siguiente = nuevo;
    }


    // Buscar un valor y devolver
    public boolean buscar(int valor) {
        Nodo actual = cabeza;

        while (actual != null) {
            if (actual.dato == valor) {
                return true;
            }
            actual = actual.siguiente; // avanzar al siguiente nodo
        }

        return false;
    }
}
