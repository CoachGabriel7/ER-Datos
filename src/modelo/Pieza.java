package modelo;

public class Pieza {
    // Datos que identifican y describen una pieza del museo.
    private final int id;
    private final String nombre;
    private final String artista;
    private final int anio;
    private final String categoria;

    // Guarda los datos recibidos al crear la pieza.
    public Pieza(int id, String nombre, String artista, int anio, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.artista = artista;
        this.anio = anio;
        this.categoria = categoria;
    }

    // Devuelve el identificador de la pieza.
    public int getId() {
        return id;
    }

    // Devuelve el nombre de la pieza.
    public String getNombre() {
        return nombre;
    }

    // Devuelve el nombre del artista.
    public String getArtista() {
        return artista;
    }

    // Devuelve el año de creación.
    public int getAnio() {
        return anio;
    }

    // Devuelve la categoría de la pieza.
    public String getCategoria() {
        return categoria;
    }

    // Prepara los datos de la pieza para mostrarlos en consola.
    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | Artista: " + artista
                + " | Año: " + anio + " | Categoría: " + categoria;
    }
}
