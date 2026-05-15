public class ArbolBinarioBusqueda {
    
    // Clase interna para representar cada nodo del árbol
    class Nodo {
        int valor;
        Nodo izquierdo;
        Nodo derecho;

        public Nodo(int valor) {
            this.valor = valor;
            izquierdo = null;
            derecho = null;
        }
    }

    // Raíz del árbol
    Nodo raiz;

    public ArbolBinarioBusqueda() {
        raiz = null;
    }

    /**
     * Inserta un valor en el árbol manteniendo las propiedades del BST.
     * @param valor El número entero a insertar.
     */
    public void insert(int valor) {
        raiz = insertRecursivo(raiz, valor);
    }

    private Nodo insertRecursivo(Nodo nodoActual, int valor) {
        // Si el árbol o subárbol está vacío, se crea el nuevo nodo aquí
        if (nodoActual == null) {
            return new Nodo(valor);
        }

        // Si el valor a insertar es menor, vamos hacia la izquierda
        if (valor < nodoActual.valor) {
            nodoActual.izquierdo = insertRecursivo(nodoActual.izquierdo, valor);
        } 
        // Si el valor a insertar es mayor, vamos hacia la derecha
        else if (valor > nodoActual.valor) {
            nodoActual.derecho = insertRecursivo(nodoActual.derecho, valor);
        }
        
        // Retornamos el nodo actual (sin cambios si ya existía el valor)
        return nodoActual;
    }

    /**
     * Busca un valor dentro del árbol.
     * @param valor El número a buscar.
     * @return true si el valor existe en el árbol, false en caso contrario.
     */
    public boolean search(int valor) {
        return searchRecursivo(raiz, valor);
    }

    private boolean searchRecursivo(Nodo nodoActual, int valor) {
        // Caso base: llegamos al final de una rama sin encontrar el valor
        if (nodoActual == null) {
            return false;
        }

        // Si encontramos el valor, retornamos true
        if (nodoActual.valor == valor) {
            return true;
        }

        // Si el valor buscado es menor, buscamos en el subárbol izquierdo
        if (valor < nodoActual.valor) {
            return searchRecursivo(nodoActual.izquierdo, valor);
        }
        
        // Si el valor buscado es mayor, buscamos en el subárbol derecho
        return searchRecursivo(nodoActual.derecho, valor);
    }

    /**
     * Elimina un nodo del árbol asegurando que siga siendo un BST válido.
     * Contempla los 3 casos: sin hijos, con 1 hijo, o con 2 hijos.
     * @param valor El valor a eliminar.
     */
    public void delete(int valor) {
        raiz = deleteRecursivo(raiz, valor);
    }

    private Nodo deleteRecursivo(Nodo nodoActual, int valor) {
        // Si el árbol está vacío
        if (nodoActual == null) {
            return nodoActual;
        }

        // Recorremos el árbol para encontrar el nodo a eliminar
        if (valor < nodoActual.valor) {
            nodoActual.izquierdo = deleteRecursivo(nodoActual.izquierdo, valor);
        } else if (valor > nodoActual.valor) {
            nodoActual.derecho = deleteRecursivo(nodoActual.derecho, valor);
        } else {
            // ¡Hemos encontrado el nodo a eliminar!

            // Caso 1: Nodo sin hijos (Hoja)
            if (nodoActual.izquierdo == null && nodoActual.derecho == null) {
                return null;
            }
            
            // Caso 2: Nodo con un solo hijo
            else if (nodoActual.izquierdo == null) {
                return nodoActual.derecho;
            } else if (nodoActual.derecho == null) {
                return nodoActual.izquierdo;
            }
            
            // Caso 3: Nodo con dos hijos
            else {
                // Encontrar el sucesor In-Order (el menor valor en el subárbol derecho)
                nodoActual.valor = valorMinimo(nodoActual.derecho);
                
                // Eliminar el sucesor In-Order que acabamos de copiar
                nodoActual.derecho = deleteRecursivo(nodoActual.derecho, nodoActual.valor);
            }
        }
        return nodoActual;
    }

    // Método de utilidad para encontrar el menor valor de un árbol/subárbol
    private int valorMinimo(Nodo nodo) {
        int minValor = nodo.valor;
        while (nodo.izquierdo != null) {
            minValor = nodo.izquierdo.valor;
            nodo = nodo.izquierdo;
        }
        return minValor;
    }

    /**
     * Imprime el recorrido In-Order del árbol (Izquierda, Raíz, Derecha).
     * El resultado debe ser de forma ascendente si es un BST.
     */
    public void recorridoInOrder() {
        inOrderRecursivo(raiz);
        System.out.println();
    }

    private void inOrderRecursivo(Nodo nodoActual) {
        if (nodoActual != null) {
            inOrderRecursivo(nodoActual.izquierdo);
            System.out.print(nodoActual.valor + " ");
            inOrderRecursivo(nodoActual.derecho);
        }
    }

    /**
     * Imprime el recorrido Pre-Order del árbol (Raíz, Izquierda, Derecha).
     */
    public void recorridoPreOrder() {
        preOrderRecursivo(raiz);
        System.out.println();
    }

    private void preOrderRecursivo(Nodo nodoActual) {
        if (nodoActual != null) {
            System.out.print(nodoActual.valor + " ");
            preOrderRecursivo(nodoActual.izquierdo);
            preOrderRecursivo(nodoActual.derecho);
        }
    }

    /**
     * Imprime el recorrido Post-Order del árbol (Izquierda, Derecha, Raíz).
     */
    public void recorridoPostOrder() {
        postOrderRecursivo(raiz);
        System.out.println();
    }

    private void postOrderRecursivo(Nodo nodoActual) {
        if (nodoActual != null) {
            postOrderRecursivo(nodoActual.izquierdo);
            postOrderRecursivo(nodoActual.derecho);
            System.out.print(nodoActual.valor + " ");
        }
    }
}
