package aed.tp2;


public class Trie <T>{
    private Nodo raiz;
    private int cardinal;


    private class Nodo {
        private T valor;
        private ArrayList<Nodo> hijos;

        // O(1)
        public Nodo( ) {
            this.valor = null; // O(1)
            this.hijos = new ArrayList<>(256); // O(1)
            for (int i = 0; i < 256; i++){ // 256 iteraciones, esta acotado entonces O(1)
                hijos.add(null); // O(1)
            }
        }
    }

    // O(1)
    public Trie() {
        this.raiz = new Nodo(); // O(1)
        this.cardinal = 0; // O(1)
    }

    // O(1)
    public int cardinal() {
        return cardinal; // O(1)
    }


    // O(1)
    private Nodo buscarHijo(Nodo padre, char letra){
        return padre.hijos.get(letra); // O(1)
    }

    // O(|L|)
    public void insertar(String nombre, T valor){
        Nodo actual = raiz; // O(1)
        Nodo padre; 

        for (int i = 0; i < nombre.length(); i++ ){ // |L| iteraciones
            char letra = nombre.charAt(i); // O(1)
            if (actual.hijos.get(letra)==null){ // O(1)
                actual.hijos.set(letra, new Nodo()); // O(1)
            }
                actual = actual.hijos.get(letra); // O(1)
            
        }

        if (actual.valor == null){ // O(1)
                cardinal +=1; // O(1)
            }

        actual.valor = valor; // O(1)

    }

  
    // O(|L|)
    public T obtener(String nombre){
        Nodo actual = raiz; // O(1)
        for(int i = 0; i < nombre.length(); i++){ // |L| iteraciones
            char letra = nombre.charAt(i); // O(1)
            actual = buscarHijo(actual, letra); // O(1)
            if(actual == null){ // O(1)
                return null; // O(1)
            }
        }
        return actual.valor; // O(1)
    }


    // O(|L|)
    public void eliminar (String nombre){
        Nodo actual = raiz; // O(1)
        for(int i = 0; i < nombre.length(); i++){ // |L| iteraciones
            char letra = nombre.charAt(i); // O(1)
            actual = buscarHijo(actual, letra); // O(1)
            if (actual == null){ // O(1)
                return; // O(1)
            }
        } //final de la palabra

        if (actual.valor != null){ // O(1)
            actual.valor = null; // O(1)
            cardinal-=1; // O(1)
        } 
        

    }


    // O(|L|)
    public boolean pertenece(String clave){
        return obtener(clave) != null; // O(|L|)
    }
}
