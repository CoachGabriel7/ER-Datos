package controlador;

import java.util.List;

import modelo.Museo;
import modelo.Pieza;
import vista.MuseoView;

public class MuseoController {
    // El modelo administra los datos y la vista interactúa con la persona.
    private final Museo museo;
    private final MuseoView vista;

    // Recibe el modelo y la vista que utilizará el controlador.
    public MuseoController(Museo museo, MuseoView vista) {
        this.museo = museo;
        this.vista = vista;
    }

    // Muestra el menú continuamente y ejecuta la opción seleccionada.
    public void iniciar() {
        boolean continuar = true;
        while (continuar) {
            int opcion = vista.mostrarMenu();
            switch (opcion) {
                case 1 -> registrarCategoria();
                case 2 -> vista.mostrarCategorias(museo.listarCategorias());
                case 3 -> consultarCategoria();
                case 4 -> registrarPieza();
                case 5 -> buscarPieza();
                case 6 -> modificarPieza();
                case 7 -> eliminarPieza();
                case 8 -> vista.mostrarPiezas(museo.listarPiezas());
                case 9 -> vista.mostrarPiezas(museo.recorrerPiezasPorNombre());
                case 10 -> buscarPorNombre();
                case 11 -> mostrarRecorrido();
                case 0 -> {
                    continuar = false;
                    vista.mostrarMensaje("Sistema finalizado.");
                }
                default -> vista.mostrarMensaje("Opción no válida.");
            }
        }
    }

    // Pide una categoría y avisa si se agregó o ya estaba registrada.
    private void registrarCategoria() {
        String categoria = vista.leerTexto("Nombre de la categoría: ");
        try {
            if (museo.agregarCategoria(categoria)) {
                vista.mostrarMensaje("Categoría registrada.");
            } else {
                vista.mostrarMensaje("Esa categoría ya está registrada.");
            }
        } catch (IllegalArgumentException excepcion) {
            vista.mostrarMensaje(excepcion.getMessage());
        }
    }

    // Indica si una categoría existe en el conjunto.
    private void consultarCategoria() {
        String categoria = vista.leerTexto("Categoría que deseas consultar: ");
        try {
            if (museo.contieneCategoria(categoria)) {
                vista.mostrarMensaje("La categoría está registrada.");
            } else {
                vista.mostrarMensaje("La categoría no está registrada.");
            }
        } catch (IllegalArgumentException excepcion) {
            vista.mostrarMensaje(excepcion.getMessage());
        }
    }

    // Pide los datos y registra la pieza en el museo.
    private void registrarPieza() {
        Pieza pieza = vista.leerPieza();
        try {
            museo.agregarPieza(pieza);
            vista.mostrarMensaje("Pieza registrada.");
        } catch (IllegalArgumentException excepcion) {
            vista.mostrarMensaje(excepcion.getMessage());
        }
    }

    // Busca una pieza por su ID y la muestra si existe.
    private void buscarPieza() {
        int id = vista.leerEntero("ID de la pieza: ");
        Pieza pieza = museo.buscarPorId(id);
        if (pieza == null) {
            vista.mostrarMensaje("No existe una pieza con ese ID.");
        } else {
            vista.mostrarPieza(pieza);
        }
    }

    // Pide los nuevos datos y modifica la pieza indicada.
    private void modificarPieza() {
        int id = vista.leerEntero("ID de la pieza que deseas modificar: ");
        String nombre = vista.leerTexto("Nuevo nombre: ");
        String artista = vista.leerTexto("Nuevo artista: ");
        int anio = vista.leerEntero("Nuevo año: ");
        String categoria = vista.leerTexto("Nueva categoría registrada: ");
        try {
            museo.modificarPieza(id, nombre, artista, anio, categoria);
            vista.mostrarMensaje("Pieza modificada.");
        } catch (IllegalArgumentException excepcion) {
            vista.mostrarMensaje(excepcion.getMessage());
        }
    }

    // Elimina la pieza indicada por su ID.
    private void eliminarPieza() {
        int id = vista.leerEntero("ID de la pieza que deseas eliminar: ");
        if (museo.eliminarPieza(id)) {
            vista.mostrarMensaje("Pieza eliminada.");
        } else {
            vista.mostrarMensaje("No existe una pieza con ese ID.");
        }
    }

    // Busca en el árbol las piezas que coinciden con el nombre ingresado.
    private void buscarPorNombre() {
        String nombre = vista.leerTexto("Nombre de la pieza: ");
        try {
            List<Pieza> piezas = museo.buscarPorNombre(nombre);
            if (piezas.isEmpty()) {
                vista.mostrarMensaje("No se encontraron piezas con ese nombre.");
            } else {
                vista.mostrarPiezas(piezas);
            }
        } catch (IllegalArgumentException excepcion) {
            vista.mostrarMensaje(excepcion.getMessage());
        }
    }

    // Muestra el recorrido inorden del árbol, de la A a la Z.
    private void mostrarRecorrido() {
        vista.mostrarMensaje("Recorrido inorden del árbol (de A a Z):");
        vista.mostrarPiezas(museo.recorrerPiezasPorNombre());
    }
}
