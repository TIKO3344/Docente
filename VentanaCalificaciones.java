package vista;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class VentanaCalificaciones extends JFrame {
    public JLabel lblDocente;
    public JTable tablaNotas;
    public DefaultTableModel modeloTabla;
    public JButton btnLlenarAleatorio;
    public JButton btnGuardar;
    public JButton btnVolver;

    public VentanaCalificaciones() {
        setTitle("Registro de Calificaciones");
        setSize(820, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);
        setLocationRelativeTo(null);

        lblDocente = new JLabel("DOCENTE 1 - Ingrese 10 notas sobre 10 por estudiante:");
        lblDocente.setBounds(20, 15, 500, 25);
        add(lblDocente);

        String[] columnas = {
            "Estudiante", "Nota 1", "Nota 2", "Nota 3", "Nota 4", "Nota 5",
            "Nota 6", "Nota 7", "Nota 8", "Nota 9", "Nota 10"
        };

        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column != 0;
            }
        };

        tablaNotas = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tablaNotas);
        scroll.setBounds(20, 50, 765, 360);
        add(scroll);

        btnLlenarAleatorio = new JButton("Generar Notas Aleatorias");
        btnLlenarAleatorio.setBounds(20, 425, 220, 35);
        add(btnLlenarAleatorio);

        btnGuardar = new JButton("Guardar en Archivo");
        btnGuardar.setBounds(290, 425, 220, 35);
        add(btnGuardar);

        btnVolver = new JButton("Volver a Docentes");
        btnVolver.setBounds(565, 425, 220, 35);
        add(btnVolver);
    }
}