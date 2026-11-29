package aed.tp2;

import java.util.ArrayList;


public class MaxHeap <T extends Comparable<T>>{
    private ArrayList<Handle> heap;


   public class Handle {
        private T valor;
        private int indice;
        
        // O(1)
        public Handle(int indice, T valor){
            this.valor = valor; // O(1)
            this.indice = indice; // O(1)
        }
        // O(1)
        public T valor(){
            return valor; // O(1)
        }

        // O(log n)
        public void modificar(T nuevoValor){
            valor = nuevoValor; // O(1)
            siftUp(indice); // O(log n)
            siftDown(indice); // O(log n)
            
        }

        // O(1)
        public boolean equals(Handle h){
            return this == h; // O(1)
        }

    }

    // O(1)
    public MaxHeap() {
        this.heap = new ArrayList<>(); // O(1)
    }
    // O(1)
    private int padre(int i){
        return (i-1)/2; // O(1)
    } 

    // O(1)
    private int izq(int i){
        return 2*i+1; // O(1)
    } 

    // O(1)
    private int der(int i){
        return 2*i+2; // O(1)
    }  

    // O(log n)
    public Handle agregar (T valor){
        Handle h = new Handle(heap.size(), valor) ; // O(1)
        heap.add(h); // O(1) 
        siftUp(heap.size()-1); // O(log n)
        return h; // O(1)
    }

    // O(log n)
    public void siftUp(int i){

        int indiceValor = i; // O(1)

        while (indiceValor > 0) { // a lo sumo O(log n) iteraciones
            int padreIndice = padre(indiceValor); // O(1)

            Handle actual = heap.get(indiceValor); // O(1)
            Handle padre = heap.get(padreIndice); // O(1)

            if (actual.valor.compareTo(padre.valor) > 0) { // O(1)
                heap.set(padreIndice, actual); // O(1)
                heap.set(indiceValor, padre); // O(1)

                actual.indice = padreIndice; // O(1)
                padre.indice = indiceValor; // O(1)
                indiceValor = padreIndice; // O(1)
            } 
            else {
                break; // O(1)
            }
        }
    }

    // O(log n)
    public void siftDown(int i) {

        int indiceValor = i; // O(1)
        int hijoIzq = izq(i); // O(1)
        int hijoDer = der(i); // O(1)
    
        if (hijoIzq < heap.size() && heap.get(hijoIzq).valor.compareTo(heap.get(indiceValor).valor) > 0) { // O(1)
            indiceValor = hijoIzq; // O(1)
        }
    
        if (hijoDer < heap.size() && heap.get(hijoDer).valor.compareTo(heap.get(indiceValor).valor) > 0) { // O(1)
            indiceValor = hijoDer; // O(1)
        }
    
        if (indiceValor != i) { // O(1)
    
            Handle actual = heap.get(i); // O(1)
            Handle hijo = heap.get(indiceValor); // O(1)
    
            heap.set(i, hijo); // O(1)
            heap.set(indiceValor, actual); // O(1)
    
            hijo.indice = i; // O(1)
            actual.indice = indiceValor; // O(1)
    
            siftDown(indiceValor); // a lo sumo O(log n) 
        }
    }

    // O(1)
    public T maximo (int i){
        return heap.get(0).valor; // O(1)
    }

    // O(1)
    public int longitud(){
        return heap.size(); // O(1)
    }


    // O(n)
    public MaxHeap<T> copia() { 
        MaxHeap<T> copia = new MaxHeap<>(); // O(1)

        for (int i = 0; i < heap.size(); i++) { // n iteraciones
            Handle h = heap.get(i); // O(1)
            Handle nuevo = copia.new Handle(i, h.valor); // O(1)
            copia.heap.add(nuevo); // O(1) 
        }

        return copia; // O(1)
    }


    // O(log n)
    public T eliminarMaximo() {
        if (heap.size()==0) { // O(1)
            return null; // O(1)
        }

        Handle max = heap.get(0); // O(1)
        Handle ultimo = heap.remove(heap.size()-1); // O(1)

        if (heap.size() > 0) { // O(1)
            heap.set(0, ultimo); // O(1)
            ultimo.indice= 0; // O(1)
            siftDown(0); // O(log n)
        }

        return max.valor; // O(1)
    }



}
