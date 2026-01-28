package msClases;

public class LESCircular {
    private Nodo head, tail;
    private int size;

    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }


    public void insertaFinal(Persona x) {
        Nodo nuevo = new Nodo(x);
        if (head == null) {
            head = nuevo;
            tail = nuevo;
            tail.next = head;
        } else {
            nuevo.next = head;
            tail.next = nuevo;
            tail = nuevo;
        }
        size++;
    }

    public void insertaInicio(Persona x) {
        Nodo nuevo = new Nodo(x);
        if (head == null) {
            head = nuevo;
            tail = nuevo;
            tail.next = head;
        } else {
            nuevo.next = head;
            head = nuevo;
            tail.next = head;
        }
        size++;
    }


    private void validarIndiceInsercion(int indice) {
        if (indice < 0 || indice > this.getSize())
            throw new IndexOutOfBoundsException("Índice de inserción inválido: " + indice);
    }

    private Nodo nodoAnterior(int index) {
        Nodo actual = head;
        for (int i = 0; i < index - 1; i++) {
            actual = actual.next;
        }
        return actual;
    }

    public boolean insertaXposicion(Persona x, int indice) {
        validarIndiceInsercion(indice);
        if (indice == 0) { insertaInicio(x); return true; }
        if (indice == size) { insertaFinal(x); return true; }
        
        Nodo nuevo = new Nodo(x);
        Nodo anterior = nodoAnterior(indice);
        nuevo.next = anterior.next;
        anterior.next = nuevo;
        size++;
        return true;
    }

    @Override
    public String toString() {
        if (this.isEmpty()) return "Lista vacía []";
        StringBuilder sb = new StringBuilder();
        Nodo actual = head;
        for (int i = 0; i < this.getSize(); i++) {
            sb.append(actual.dato.toString());
            if (i < this.getSize() - 1) sb.append("\n -> ");
            actual = actual.next;
        }
        return sb.toString();
    }

    
 // --- NUEVOS MÉTODOS DE ELIMINACIÓN ---

    public boolean eliminaInicio() {
        if (isEmpty()) return false;
        if (size == 1) {
            head = null;
            tail = null;
        } else {
            head = head.next;
            tail.next = head; // Mantiene la circularidad
        }
        size--;
        return true;
    }

    public boolean eliminaFinal() {
        if (isEmpty()) return false;
        if (size == 1) {
            return eliminaInicio();
        }
        // Buscamos el penúltimo (el que está antes de tail)
        Nodo anterior = nodoAnterior(size - 1); 
        anterior.next = head; // El penúltimo ahora apunta al inicio
        tail = anterior;      // El penúltimo ahora es la cola
        size--;
        return true;
    }

    public boolean eliminaXposicion(int indice) {
        // Validar si el índice existe (0 a size-1)
        if (indice < 0 || indice >= size) return false;

        if (indice == 0) return eliminaInicio();
        if (indice == size - 1) return eliminaFinal();

        // Eliminar en medio
        Nodo anterior = nodoAnterior(indice);
        anterior.next = anterior.next.next;
        size--;
        return true;
    }
}