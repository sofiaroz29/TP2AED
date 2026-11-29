package aed.tp2;

import java.util.NoSuchElementException;

public class ListaEnlazada<T> {
    // Completar atributos privados

    private Nodo primero;
    private Nodo ultimo;

    private class Nodo {
        // Completar
        T valor;
        Nodo sig;
        Nodo ant;
        Nodo(T v) { valor = v; } // O(1)
    }

    // O(1)
    public ListaEnlazada() {
        primero = null; // O(1)
        ultimo = null; // O(1)
    }

    // O(n)
    public int longitud() {
        int contador = 0; // O(1)
        Nodo actual = primero; // O(1)
        while (actual != null) { // n iteraciones
            contador++; // O(1)
            actual = actual.sig; // O(1)
        }

        return contador; // O(1)
    }

    // O(1)
    public void agregarAdelante(T elem) {
        Nodo nuevo = new Nodo(elem); // O(1)
        if (primero == null){ // O(1)
            primero = nuevo; // O(1)
            ultimo = nuevo; // O(1)
        }
        else {
            nuevo.sig = primero; // O(1)
            primero.ant = nuevo; // O(1)
            primero = nuevo; // O(1)
        }
    }

    // O(1)
    public void agregarAtras(T elem) {
        Nodo nuevo = new Nodo(elem); // O(1)
        if (primero == null){ // O(1)
            primero = nuevo; // O(1)
            ultimo = nuevo; // O(1)
        }
        else {
            ultimo.sig = nuevo; // O(1)
            nuevo.ant = ultimo; // O(1)
            ultimo = nuevo; // O(1)
        }
    }

    // O(n)
    public T obtener(int i) {

        Nodo actual = primero; // O(1)

        for (int j = 0; j<i; j++){ // i iteraciones, peor caso O(n)
            actual = actual.sig; // O(1)
        }
        return actual.valor; // O(1)

    }

    // O(n)
    public void eliminar(int i) {
        Nodo actual = primero; // O(1)
        Nodo prev = primero; // O(1)
        for (int j = 0; j < i; j++) { // i iteraciones, peor caso O(n)
            prev = actual; // O(1)
            actual = actual.sig; // O(1)
        }
        if (i == 0) { // O(1)
            primero = actual.sig; // O(1)
            if (primero != null) { // O(1)
                primero.ant = null; // O(1)
            } 
            else {
                ultimo = null; // O(1)
            }
        } 
        
        else {
            prev.sig = actual.sig; // O(1)
            if (actual.sig != null) { // O(1)
                actual.sig.ant = prev; // O(1)
            } 
            
            else {
                ultimo = prev; // O(1)
            }
        }

    }

    // O(n)
    public void modificarPosicion(int indice, T elem) {
        Nodo actual = primero; // O(1)
        for (int j = 0; j < indice; j++){ // indice iteraciones, peor caso O(n)
            if (actual != null){ // O(1)
                actual = actual.sig; // O(1)
            }

        }

        actual.valor = elem; // O(1)
    }

    // O(n)
    public ListaEnlazada(ListaEnlazada<T> lista) {

        Nodo actual = lista.primero; // O(1)
        while (actual != null) { // n iteraciones
            agregarAtras(actual.valor); // O(1)
            actual = actual.sig; // O(1)
        }
    }
    
    // O(n^2)
    @Override
    public String toString() {
        String result = "["; // O(1)
        Nodo actual = primero; // O(1)
        while (actual!=null){ // n iteraciones
            result = result+actual.valor.toString(); // O(n) 
            if (actual.sig != null){ // O(1)
                result= result +  ", "; // O(n)
            }
            actual = actual.sig; // O(1)
        } // total del ciclo: O(n^2)
        result = result + "]"; // O(n)

        return result; // O(1)
    }

    public class ListaIterador{
        private Nodo actual;
        private Nodo ultimo;

        // O(1)
        public boolean haySiguiente() {
            return actual != null; // O(1)
        }
        
        // O(1)
        public boolean hayAnterior() {
            if (actual == null) { // O(1)
                return ultimo != null; // O(1)
            }
            return actual.ant != null; // O(1)
        }

        // O(1)
        public T siguiente() {
            if (actual == null) { // O(1)
                throw new NoSuchElementException("No hay siguiente elemento en la lista"); // O(1)
            }

            T resultado = actual.valor; // O(1)
            actual = actual.sig; // O(1)
            return resultado; // O(1)
        }
        
        // O(1)
        public T anterior() {
            if (actual == null) { // O(1)
                if (ultimo == null) { // O(1)
                    throw new NoSuchElementException("No hay anterior elemento en la lista"); // O(1)
                }
                actual = ultimo; // O(1)
                return actual.valor; // O(1)
            }

            if (actual.ant == null) { // O(1)
                throw new NoSuchElementException("No hay anterior elemento en la lista"); // O(1)
            }

            actual = actual.ant; // O(1)
            return actual.valor; // O(1)
        }
    }

    // O(1)
    public ListaIterador iterador() {
        ListaIterador it = new ListaIterador(); // O(1)
        it.actual = primero; // O(1)
        it.ultimo = ultimo; // O(1)
        return it; // O(1)
    }

}
