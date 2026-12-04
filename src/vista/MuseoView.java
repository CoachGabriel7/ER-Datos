package vista;

import java.util.List;
import java.util.Scanner;
import modelo.Pieza;

public class MuseoView {
    // Lee las respuestas que se escriben en la consola.
    private final Scanner entrada = new Scanner(System.in);

    // Muestra las opciones y devuelve el número elegido.
    public int mostrarMenu() {
        System.out.println("\n ---SISTEMA DE GESTIÓN DEL MUSEO ---");
        System.out.println("1. Registrar categoría");
        System.out.println("2. Listar categorías");
        System.out.println("3. Consultar categoría");
        System.out.println("4. Registrar pieza");
        System.out.println("5. Buscar pieza por ID");
        System.out.println("6. Modificar pieza");
        System.out.println("7. Eliminar pieza");
        System.out.println("8. Listar piezas por ID");
        System.out.println("9. Mostrar catálogo alfabético");
        System.out.println("10. Buscar piezas por nombre");
        System.out.println("11. Mostrar recorrido del árbol");
        System.out.println("0. Salir");
        return leerEntero("Elige una opción: ");
    }

    // Muestra un mensaje y devuelve el texto que se escribió.
    public String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return entrada.nextLine().trim();
    }

    // Repite la pregunta hasta que se escriba un número entero válido.
    public int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = entrada.nextLine().trim();
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException excepcion) {
                System.out.println("Ingresa un número válido.");
            }
        }
    }

    // Pide los datos necesarios y prepara una pieza nueva.
    public Pieza leerPieza() {
        int id = leerEntero("ID: ");
        String nombre = leerTexto("Nombre: ");
        String artista = leerTexto("Artista: ");
        int anio = leerEntero("Año: ");
        String categoria = leerTexto("Categoría registrada: ");
        return new Pieza(id, nombre, artista, anio, categoria);
    }

    // Muestra una pieza en una sola línea.
    public void mostrarPieza(Pieza pieza) {
        System.out.println(pieza);
    }

    // Muestra todas las piezas de la lista o avisa si está vacía.
    public void mostrarPiezas(List<Pieza> piezas) {
        if (piezas.isEmpty()) {
            System.out.println("No hay piezas para mostrar.");
            return;
        }
        for (Pieza pieza : piezas) {
            mostrarPieza(pieza);
        }
    }

    // Muestra las categorías registradas o avisa si no hay ninguna.
    public void mostrarCategorias(List<String> categorias) {
        if (categorias.isEmpty()) {
            System.out.println("No hay categorías registradas.");
            return;
        }
        for (String categoria : categorias) {
            System.out.println("- " + categoria);
        }
    }

    // Escribe un mensaje en la consola.
    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}
