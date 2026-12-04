import controlador.MuseoController;
import modelo.Museo;
import vista.MuseoView;

public class App {
    // Prepara el modelo, la vista y el controlador, y comienza el programa.
    public static void main(String[] args) {
        Museo museo = new Museo();
        MuseoView vista = new MuseoView();
        MuseoController controlador = new MuseoController(museo, vista);
        controlador.iniciar();
    }
}
