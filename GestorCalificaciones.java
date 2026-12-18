package modelo;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class GestorCalificaciones {
    private double[][][] notasDocentes;
    private boolean[] tieneDatos;

    public GestorCalificaciones() {
        notasDocentes = new double[5][30][10];
        tieneDatos = new boolean[5];
        cargarNotasArchivo();
    }

    public boolean docenteTieneDatos(int numDocente) {
        return tieneDatos[numDocente - 1];
    }

    public double[][] getNotasDocente(int numDocente) {
        return notasDocentes[numDocente - 1];
    }

    public void setNotasDocente(int numDocente, double[][] notas) {
        notasDocentes[numDocente - 1] = notas;
        tieneDatos[numDocente - 1] = true;
        guardarNotasArchivo();
    }

    public void guardarNotasArchivo() {
        try {
            FileWriter fw = new FileWriter("notas.txt", false);
            for (int d = 0; d < 5; d++) {
                if (tieneDatos[d]) {
                    for (int i = 0; i < 30; i++) {
                        String linea = "Docente" + (d + 1) + ",estudiante" + (i + 1);
                        for (int j = 0; j < 10; j++) {
                            linea += "," + notasDocentes[d][i][j];
                        }
                        fw.write(linea + "\n");
                    }
                }
            }
            fw.close();
        } catch (Exception e) {
            System.out.println("Error al guardar en notas.txt");
        }
    }

    public void cargarNotasArchivo() {
        File archivo = new File("notas.txt");
        if (!archivo.exists()) {
            return;
        }
        try {
            BufferedReader br = new BufferedReader(new FileReader(archivo));
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length >= 12 && partes[0].startsWith("Docente")) {
                    int numDocente = Integer.parseInt(partes[0].replace("Docente", ""));
                    int numEst = Integer.parseInt(partes[1].replace("estudiante", ""));
                    if (numDocente >= 1 && numDocente <= 5 && numEst >= 1 && numEst <= 30) {
                        for (int j = 0; j < 10; j++) {
                            notasDocentes[numDocente - 1][numEst - 1][j] = Double.parseDouble(partes[j + 2]);
                        }
                        tieneDatos[numDocente - 1] = true;
                    }
                }
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error al cargar notas.txt");
        }
    }
}