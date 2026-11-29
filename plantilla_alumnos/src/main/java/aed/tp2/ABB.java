package aed.tp2;
import java.util.NoSuchElementException;


public class ABB <C extends Comparable<C>, V>{
    private Nodo raiz;
    private int cardinal;

    private class Nodo {
        private C clave;
        private V valor;
        private Nodo izq;
        private Nodo der;
        private Nodo padre;

        // O(1)
        public Nodo(C clave, V valor) {
            this.clave = clave; // O(1)
            this.valor = valor; // O(1)
            this.izq = null; // O(1)
            this.der = null; // O(1)
            this.padre = null; // O(1)
        }
    }

    // O(1)
    public ABB() {
        this.raiz=null; // O(1)
        this.cardinal=0; // O(1)
    }

    // O(1)
    public int cardinal() {
        return cardinal; // O(1)
    }

    // O(log n) promedio, O(n) peor caso
    public C minimo(){
        if(raiz == null){ // O(1)
            return null; // O(1)
        }
        Nodo _actual = raiz; // O(1)
        while (_actual.izq!=null){ // O(log n) prom, O(n) peor
            _actual = _actual.izq; // O(1)
        }
        return _actual.clave; // O(1)
    }

    // O(log n) promedio, O(n) peor caso
    public C maximo(){
        if(raiz == null){ // O(1)
            return null; // O(1)
        }
        Nodo _actual = raiz; // O(1)
        while (_actual.der!=null){ // O(log n) prom, O(n) peor
            _actual = _actual.der; // O(1)
        }
        return _actual.clave; // O(1)
    }

    // O(log n) promedio, O(n) peor caso
    public void insertar(C clave, V valor){
        if(raiz == null){ // O(1)
            raiz = new Nodo(clave, valor); // O(1)
            cardinal += 1; // O(1)
            return; // O(1)
        }

        Nodo _actual = raiz; // O(1)
        boolean listo = false; // O(1)
        while(!listo){ // O(log n) prom, O(n) peor
            if(clave.compareTo(_actual.clave) < 0){ // O(1)
                if(_actual.izq == null){ // O(1)
                    Nodo nuevo = new Nodo(clave, valor); // O(1)
                    nuevo.padre = _actual; // O(1)
                    _actual.izq = nuevo; // O(1)
                    cardinal += 1; // O(1)
                    listo = true; // O(1)
                }
                else{
                    _actual = _actual.izq; // O(1)
                }
            }
            else if(clave.compareTo(_actual.clave) > 0){ // O(1)
                if(_actual.der == null){ // O(1)
                    Nodo nuevo = new Nodo(clave, valor); // O(1)
                    nuevo.padre = _actual; // O(1)
                    _actual.der = nuevo; // O(1)
                    cardinal += 1; // O(1)
                    listo = true; // O(1)
                }
                else{
                    _actual = _actual.der; // O(1)
                }
            }
            else{
                _actual.valor = valor; // O(1)
                listo = true; // O(1)
            }
        }
    }

    // O(log n) promedio, O(n) peor caso
    public boolean pertenece(C clave){
        Nodo _actual=raiz; // O(1)
        while (_actual != null){ // O(log n) prom, O(n) peor
            if(clave.compareTo(_actual.clave) == 0){ // O(1)
                return true; // O(1)
            }
            else if(clave.compareTo(_actual.clave) > 0){ // O(1)
                _actual = _actual.der; // O(1)
            }
            else{
                _actual = _actual.izq; // O(1)
            }
        }
        return false; // O(1)
    }

    // O(log n) promedio, O(n) peor caso
    public V obtener(C clave){
        Nodo _actual = raiz; // O(1)
        while (_actual != null){ // O(log n) prom, O(n) peor
            int cmp = clave.compareTo(_actual.clave); // O(1)
            if(cmp == 0){ // O(1)
                return _actual.valor; // O(1)
            }
            else if(cmp > 0){ // O(1)
                _actual = _actual.der; // O(1)
            }
            else{
                _actual = _actual.izq; // O(1)
            }
        }
        return null; // O(1)
    }

    // O(log n) promedio, O(n) peor caso
    public void eliminar(C clave){
        Nodo actual = raiz; // O(1)
        Nodo padre = null; // O(1)

        while (actual != null && clave.compareTo(actual.clave) != 0) { // O(log n) prom, O(n) peor
            padre = actual; // O(1)

            if (clave.compareTo(actual.clave) < 0) { // O(1)
                actual = actual.izq; // O(1)
            } else {
                actual = actual.der; // O(1)
            }
        }

        if (actual == null) { // O(1)
            return; // O(1)
        }

        if (actual.izq == null && actual.der == null) { // O(1)
            if (padre == null) { // O(1)
                raiz = null; // O(1)
            } else if (padre.izq == actual) { // O(1)
                padre.izq = null; // O(1)
            } else {
                padre.der = null; // O(1)
            }
        }

        else if (actual.izq == null || actual.der == null) { // O(1)
           Nodo hijo = actual.izq; // O(1)
            if (hijo == null) { // O(1)
                hijo = actual.der; // O(1)
            }

            hijo.padre = padre; // O(1)

            if (padre == null) { // O(1)
                raiz = hijo; // O(1)
            } 
            else if (padre.izq == actual) { // O(1)
                padre.izq = hijo; // O(1)
            } 
            else {
                padre.der = hijo; // O(1)
            }
        }

        else {
            Nodo p = actual; // O(1)
            Nodo sucesor = actual.der; // O(1)

            while (sucesor.izq != null) { // O(log n) prom, O(n) peor
                p = sucesor; // O(1)
                sucesor = sucesor.izq; // O(1)
            }

            actual.clave = sucesor.clave; // O(1)
            actual.valor = sucesor.valor; // O(1)
            if (sucesor.der != null) { // O(1)
                sucesor.der.padre = p; // O(1)
            }

            if (p == actual) { // O(1)
                p.der = sucesor.der; // O(1)
            } else {
                p.izq = sucesor.der; // O(1)
            }
        }
        cardinal -= 1; // O(1)
    }

    // O(n^2)
    public String toString(){
        String resultado = "{"; // O(1)

        if(raiz != null){ // O(1)
            C _ultimo = minimo(); // O(log n) prom, O(n) peor
            resultado += _ultimo; // O(1)

            while (_ultimo != null){ // n iteraciones
                C _sucesor = null; // O(1)
                Nodo _actual = raiz; // O(1)
                while (_actual!=null){ // O(log n) prom, O(n) peor
                    if(_actual.clave.compareTo(_ultimo)>0){ // O(1)
                        _sucesor = _actual.clave; // O(1)
                        _actual = _actual.izq; // O(1)
                    }
                    else{
                        _actual = _actual.der; // O(1)
                    }
                }
                if(_sucesor != null){ // O(1)
                    resultado += "," + _sucesor; // O(n) 
                }
                _ultimo = _sucesor; // O(1)
            } // total del ciclo: O(n^2)
        }

        return resultado + "}"; // O(n)
    }


    public class ABB_Iterador {
        private Nodo _actual;

        // O(log n) promedio, O(n) peor caso
        public ABB_Iterador() {
            _actual = raiz; // O(1)
            if (_actual != null) { // O(1)
                while (_actual.izq != null) { // O(log n) prom, O(n) peor
                    _actual = _actual.izq; // O(1)
                }
            }
        }

        // O(1)
        public boolean haySiguiente() {
            return _actual != null; // O(1)
        }

        // O(log n) promedio, O(n) peor caso 
        public C siguiente() {
           C res = _actual.clave; // O(1)

            if (_actual.der != null) { // O(1)
                _actual = _actual.der; // O(1)
                while (_actual.izq != null) { // O(log n) prom, O(n) peor
                    _actual = _actual.izq; // O(1)
                }
            }
            else {
                Nodo n = _actual; // O(1)
                while (n.padre != null && n.padre.der == n) { // O(log n) prom, O(n) peor
                    n = n.padre; // O(1)
                }
                _actual = n.padre; // O(1)
            }
            return res; // O(1)
        }
    }

    // O(log n) promedio, O(n) peor caso
    public ABB_Iterador iterador() {
        return new ABB_Iterador(); // O(log n) prom, O(n) peor
    }
}
