package control;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import modelo.GestorCalificaciones;
import modelo.HiloDocente;
import vista.VentanaCalificaciones;
import vista.VentanaDocentes;

public class ControladorNotas implements ActionListener {
    private VentanaDocentes vistaDocentes;
    private VentanaCalificaciones vistaCalif;
    private GestorCalificaciones modelo;
    private int docenteActual = 1;

    public ControladorNotas(VentanaDocentes vistaDocentes, VentanaCalificaciones vistaCalif, GestorCalificaciones modelo) {
        this.vistaDocentes = vistaDocentes;
        this.vistaCalif = vistaCalif;
        this.modelo = modelo;

        this.vistaDocentes.btnDocente1.addActionListener(this);
        this.vistaDocentes.btnDocente2.addActionListener(this);
        this.vistaDocentes.btnDocente3.addActionListener(this);
        this.vistaDocentes.btnDocente4.addActionListener(this);
        this.vistaDocentes.btnDocente5.addActionListener(this);
        this.vistaDocentes.btnVerSalidas.addActionListener(this);

        this.vistaCalif.btnLlenarAleatorio.addActionListener(this);
        this.vistaCalif.btnGuardar.addActionListener(this);
        this.vistaCalif.btnVolver.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vistaDocentes.btnDocente1) {
            abrirVentanaDocente(1);
        } else if (e.getSource() == vistaDocentes.btnDocente2) {
            abrirVentanaDocente(2);
        } else if (e.getSource() == vistaDocentes.btnDocente3) {
            abrirVentanaDocente(3);
        } else if (e.getSource() == vistaDocentes.btnDocente4) {
            abrirVentanaDocente(4);
        } else if (e.getSource() == vistaDocentes.btnDocente5) {
            abrirVentanaDocente(5);
        } else if (e.getSource() == vistaDocentes.btnVerSalidas) {
            ejecutarHilosYSalidas();
        } else if (e.getSource() == vistaCalif.btnLlenarAleatorio) {
            llenarNotasAleatorias();
        } else if (e.getSource() == vistaCalif.btnGuardar) {
            guardarCalificaciones();
        } else if (e.getSource() == vistaCalif.btnVolver) {
            vistaCalif.setVisible(false);
            vistaDocentes.setVisible(true);
        }
    }

    private void abrirVentanaDocente(int numDocente) {
        docenteActual = numDocente;
        vistaCalif.lblDocente.setText("DOCENTE " + numDocente + " - Ingrese 10 notas sobre 10 por estudiante:");
        vistaCalif.modeloTabla.setRowCount(0);

        boolean cargado = modelo.docenteTieneDatos(numDocente);
        double[][] notas = modelo.getNotasDocente(numDocente);

        for (int i = 0; i < 30; i++) {
            Object[] fila = new Object[11];
            fila[0] = "estudiante" + (i + 1);
            for (int j = 0; j < 10; j++) {
                if (cargado) {
                    fila[j + 1] = notas[i][j];
                } else {
                    fila[j + 1] = "";
                }
            }
            vistaCalif.modeloTabla.addRow(fila);
        }

        vistaDocentes.setVisible(false);
        vistaCalif.setVisible(true);
    }

    private void llenarNotasAleatorias() {
        for (int i = 0; i < 30; i++) {
            for (int j = 0; j < 10; j++) {
                double nota = Math.round((Math.random() * 10.0) * 10.0) / 10.0;
                while (nota <= 2.0) {
                    nota = Math.round((2.1 + Math.random() * 7.9) * 10.0) / 10.0;
                }
                vistaCalif.modeloTabla.setValueAt(nota, i, j + 1);
            }
        }
    }

    private void guardarCalificaciones() {
        if (vistaCalif.tablaNotas.isEditing()) {
            vistaCalif.tablaNotas.getCellEditor().stopCellEditing();
        }

        double[][] notas = new double[30][10];

        for (int i = 0; i < 30; i++) {
            for (int j = 0; j < 10; j++) {
                Object celda = vistaCalif.modeloTabla.getValueAt(i, j + 1);
                String texto = (celda == null) ? "" : celda.toString().trim();

                if (texto.isEmpty()) {
                    JOptionPane.showMessageDialog(vistaCalif, "Falta ingresar la Nota " + (j + 1) + " de estudiante" + (i + 1));
                    return;
                }

                double valor = 0;
                try {
                    valor = Double.parseDouble(texto);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(vistaCalif, "Error en la nota de estudiante" + (i + 1) + ", Nota " + (j + 1));
                    return;
                }

                if (valor < 0 || valor > 10) {
                    JOptionPane.showMessageDialog(vistaCalif, "Las notas deben estar entre 0 y 10.");
                    return;
                }

                while (valor <= 2.0) {
                    String nueva = JOptionPane.showInputDialog(
                        vistaCalif,
                        "estudiante" + (i + 1) + " tiene Nota " + (j + 1) + " = " + valor + " (<= 2).\n" +
                        "Se solicita un nuevo trabajo. Ingrese la nueva nota (mayor a 2 y hasta 10):"
                    );
                    if (nueva == null) {
                        return;
                    }
                    try {
                        valor = Double.parseDouble(nueva);
                        if (valor > 10) {
                            valor = 0;
                        }
                    } catch (Exception ex) {
                        valor = 0;
                    }
                    vistaCalif.modeloTabla.setValueAt(valor, i, j + 1);
                }

                notas[i][j] = valor;
            }
        }

        modelo.setNotasDocente(docenteActual, notas);
        JOptionPane.showMessageDialog(vistaCalif, "Calificaciones del Docente " + docenteActual + " guardadas en notas.txt");
    }

    private void ejecutarHilosYSalidas() {
        StringBuilder salidaTotal = new StringBuilder();

        HiloDocente hilo1 = new HiloDocente(1, modelo, salidaTotal);
        HiloDocente hilo2 = new HiloDocente(2, modelo, salidaTotal);
        HiloDocente hilo3 = new HiloDocente(3, modelo, salidaTotal);
        HiloDocente hilo4 = new HiloDocente(4, modelo, salidaTotal);
        HiloDocente hilo5 = new HiloDocente(5, modelo, salidaTotal);

        try {
            hilo1.start();
            hilo1.join();

            hilo2.start();
            hilo2.join();

            hilo3.start();
            hilo3.join();

            hilo4.start();
            hilo4.join();

            hilo5.start();
            hilo5.join();
        } catch (InterruptedException ex) {
            System.out.println("Error en la sincronizacion de hilos.");
        }

        JTextArea area = new JTextArea(salidaTotal.toString(), 25, 90);
        area.setEditable(false);
        area.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JOptionPane.showMessageDialog(vistaDocentes, new JScrollPane(area), "Salidas de los 5 Docentes", JOptionPane.PLAIN_MESSAGE);
    }
}