package vista;

import javax.swing.JButton;
import javax.swing.JFrame;

public class VentanaDocentes extends JFrame {
    public JButton btnDocente1;
    public JButton btnDocente2;
    public JButton btnDocente3;
    public JButton btnDocente4;
    public JButton btnDocente5;
    public JButton btnVerSalidas;

    public VentanaDocentes() {
        setTitle("Seleccion de Docentes");
        setSize(420, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);
        setLocationRelativeTo(null);

        btnDocente1 = new JButton("Docente1");
        btnDocente1.setBounds(60, 30, 280, 42);
        getContentPane().add(btnDocente1);

        btnDocente2 = new JButton("Docente2");
        btnDocente2.setBounds(60, 82, 280, 42);
        getContentPane().add(btnDocente2);

        btnDocente3 = new JButton("Docente3");
        btnDocente3.setBounds(60, 134, 280, 42);
        getContentPane().add(btnDocente3);

        btnDocente4 = new JButton("Docente4");
        btnDocente4.setBounds(60, 186, 280, 42);
        getContentPane().add(btnDocente4);

        btnDocente5 = new JButton("Docente5");
        btnDocente5.setBounds(60, 238, 280, 42);
        getContentPane().add(btnDocente5);

        btnVerSalidas = new JButton("Generar Salidas ");
        btnVerSalidas.setBounds(60, 300, 280, 38);
        getContentPane().add(btnVerSalidas);
    }
}