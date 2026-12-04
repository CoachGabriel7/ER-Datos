package modelo;

import java.util.ArrayList;
import java.util.List;

public class ArbolPiezas {
    // El árbol se ordena por nombre y usa el ID para desempatar.
    private Nodo raiz;

    // Inserta una pieza en la posición que le corresponde.
    public void agregar(Pieza pieza) {
        raiz = agregar(raiz, pieza);
    }

    // Busca la pieza y la quita del árbol.
    public void eliminar(Pieza pieza) {
        raiz = eliminar(raiz, pieza);
    }

    // Devuelve todas las piezas cuyo nombre coincide con el indicado.
    public List<Pieza> buscarPorNombre(String nombre) {
        List<Pieza> encontradas = new ArrayList<>();
        buscarPorNombre(raiz, nombre.trim(), encontradas);
        return encontradas;
    }

    // Recorre el árbol de izquierda a derecha para obtener el orden alfabético.
    public List<Pieza> recorridoInOrden() {
        List<Pieza> piezas = new ArrayList<>();
        recorridoInOrden(raiz, piezas);
        return piezas;
    }

    // Compara la pieza con cada nodo para encontrar dónde insertarla.
    private Nodo agregar(Nodo actual, Pieza pieza) {
        if (actual == null) {
            return new Nodo(pieza);
        }

        if (comparar(pieza, actual.pieza) < 0) {
            actual.izquierda = agregar(actual.izquierda, pieza);
        } else {
            actual.derecha = agregar(actual.derecha, pieza);
        }
        return actual;
    }

    // Elimina el nodo y conecta sus hijos para mantener el árbol.
    private Nodo eliminar(Nodo actual, Pieza pieza) {
        if (actual == null) {
            return null;
        }

        int comparacion = comparar(pieza, actual.pieza);
        if (comparacion < 0) {
            actual.izquierda = eliminar(actual.izquierda, pieza);
        } else if (comparacion > 0) {
            actual.derecha = eliminar(actual.derecha, pieza);
        } else if (actual.izquierda == null) {
            return actual.derecha;
        } else if (actual.derecha == null) {
            return actual.izquierda;
        } else {
            Nodo sucesor = encontrarMenor(actual.derecha);
            actual.pieza = sucesor.pieza;
            actual.derecha = eliminar(actual.derecha, sucesor.pieza);
        }
        return actual;
    }

    // Encuentra la pieza con el menor nombre desde este nodo.
    private Nodo encontrarMenor(Nodo actual) {
        while (actual.izquierda != null) {
            actual = actual.izquierda;
        }
        return actual;
    }

    // Compara nombres; si son iguales, busca también por el ID.
    private void buscarPorNombre(Nodo actual, String nombre, List<Pieza> encontradas) {
        if (actual == null) {
            return;
        }

        int comparacion = nombre.compareToIgnoreCase(actual.pieza.getNombre());
        if (comparacion < 0) {
            buscarPorNombre(actual.izquierda, nombre, encontradas);
        } else if (comparacion > 0) {
            buscarPorNombre(actual.derecha, nombre, encontradas);
        } else {
            encontradas.add(actual.pieza);
            buscarPorNombre(actual.izquierda, nombre, encontradas);
            buscarPorNombre(actual.derecha, nombre, encontradas);
        }
    }

    // Visita primero la rama izquierda, luego el nodo y después la derecha.
    private void recorridoInOrden(Nodo actual, List<Pieza> piezas) {
        if (actual == null) {
            return;
        }
        recorridoInOrden(actual.izquierda, piezas);
        piezas.add(actual.pieza);
        recorridoInOrden(actual.derecha, piezas);
    }

    // Compara dos piezas por nombre y usa el ID para desempatar.
    private int comparar(Pieza primera, Pieza segunda) {
        int comparacion = primera.getNombre().compareToIgnoreCase(segunda.getNombre());
        if (comparacion != 0) {
            return comparacion;
        }
        return Integer.compare(primera.getId(), segunda.getId());
    }

    private static class Nodo {
        // Pieza guardada en este nodo y sus dos ramas.
        private Pieza pieza;
        private Nodo izquierda;
        private Nodo derecha;

        // Crea un nodo nuevo para guardar una pieza.
        private Nodo(Pieza pieza) {
            this.pieza = pieza;
        }
    }
}
