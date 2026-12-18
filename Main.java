package control;

import modelo.GestorCalificaciones;
import vista.VentanaCalificaciones;
import vista.VentanaDocentes;

public class Main {
    public static void main(String[] args) {
        GestorCalificaciones modelo = new GestorCalificaciones();
        VentanaDocentes vistaDocentes = new VentanaDocentes();
        VentanaCalificaciones vistaCalif = new VentanaCalificaciones();

        new ControladorNotas(vistaDocentes, vistaCalif, modelo);
        vistaDocentes.setVisible(true);
    }
}