package modelo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class Museo {
    // Guarda cada pieza usando su ID para encontrarla directamente.
    private final Map<Integer, Pieza> piezas = new HashMap<>();
    // Guarda las categorías sin repetirlas, aunque cambien las mayúsculas.
    private final Set<String> categorias = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
    // Organiza las piezas por nombre para buscarlas y mostrarlas en orden.
    private final ArbolPiezas arbol = new ArbolPiezas();

    // Agrega una categoría y devuelve false si ya estaba registrada.
    public boolean agregarCategoria(String categoria) {
        String nombre = validarTexto(categoria, "La categoría");
        return categorias.add(nombre);
    }

    // Devuelve las categorías registradas en orden alfabético.
    public List<String> listarCategorias() {
        List<String> lista = new ArrayList<>(categorias);
        lista.sort(String.CASE_INSENSITIVE_ORDER);
        return lista;
    }

    // Revisa si la categoría ya está registrada.
    public boolean contieneCategoria(String categoria) {
        return categorias.contains(validarTexto(categoria, "La categoría"));
    }

    // Agrega la pieza al diccionario y al árbol si sus datos son válidos.
    public void agregarPieza(Pieza pieza) {
        validarPieza(pieza);
        if (piezas.containsKey(pieza.getId())) {
            throw new IllegalArgumentException("Ya existe una pieza con ese ID.");
        }
        validarCategoria(pieza.getCategoria());
        Pieza piezaValidada = new Pieza(
                pieza.getId(),
                validarTexto(pieza.getNombre(), "El nombre"),
                validarTexto(pieza.getArtista(), "El artista"),
                validarAnio(pieza.getAnio()),
                validarTexto(pieza.getCategoria(), "La categoría"));
        piezas.put(piezaValidada.getId(), piezaValidada);
        arbol.agregar(piezaValidada);
    }

    // Busca una pieza directamente por su ID; devuelve null si no existe.
    public Pieza buscarPorId(int id) {
        return piezas.get(id);
    }

    // Actualiza la pieza en el diccionario y también en el árbol.
    public void modificarPieza(int id, String nombre, String artista, int anio, String categoria) {
        Pieza anterior = piezas.get(id);
        if (anterior == null) {
            throw new IllegalArgumentException("No existe una pieza con ese ID.");
        }

        Pieza actualizada = new Pieza(
                id,
                validarTexto(nombre, "El nombre"),
                validarTexto(artista, "El artista"),
                validarAnio(anio),
                validarTexto(categoria, "La categoría"));
        validarCategoria(actualizada.getCategoria());

        arbol.eliminar(anterior);
        piezas.put(id, actualizada);
        arbol.agregar(actualizada);
    }

    // Elimina la pieza de ambas estructuras y devuelve si se encontró.
    public boolean eliminarPieza(int id) {
        Pieza pieza = piezas.remove(id);
        if (pieza == null) {
            return false;
        }
        arbol.eliminar(pieza);
        return true;
    }

    // Devuelve las piezas ordenadas por su ID.
    public List<Pieza> listarPiezas() {
        List<Pieza> lista = new ArrayList<>(piezas.values());
        lista.sort(Comparator.comparingInt(Pieza::getId));
        return lista;
    }

    // Busca en el árbol todas las piezas que tengan ese nombre.
    public List<Pieza> buscarPorNombre(String nombre) {
        return arbol.buscarPorNombre(validarTexto(nombre, "El nombre"));
    }

    // Devuelve las piezas en el orden alfabético del árbol.
    public List<Pieza> recorrerPiezasPorNombre() {
        return arbol.recorridoInOrden();
    }

    // Revisa que la pieza tenga ID, nombre, artista, año y categoría válidos.
    private void validarPieza(Pieza pieza) {
        if (pieza == null) {
            throw new IllegalArgumentException("La pieza no puede estar vacía.");
        }
        if (pieza.getId() <= 0) {
            throw new IllegalArgumentException("El ID debe ser mayor que cero.");
        }
        validarTexto(pieza.getNombre(), "El nombre");
        validarTexto(pieza.getArtista(), "El artista");
        validarTexto(pieza.getCategoria(), "La categoría");
        validarAnio(pieza.getAnio());
    }

    // Evita asignar a una pieza una categoría que no se haya registrado.
    private void validarCategoria(String categoria) {
        if (!categorias.contains(validarTexto(categoria, "La categoría"))) {
            throw new IllegalArgumentException("Registra la categoría antes de usarla.");
        }
    }

    // Acepta solamente años mayores que cero.
    private int validarAnio(int anio) {
        if (anio <= 0) {
            throw new IllegalArgumentException("El año debe ser mayor que cero.");
        }
        return anio;
    }

    // Quita espacios al inicio y al final, y rechaza textos vacíos.
    private String validarTexto(String texto, String campo) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " no puede estar vacío.");
        }
        return texto.trim();
    }

}
