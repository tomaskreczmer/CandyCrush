package Logica;

import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.swing.JTextArea;

public class PuntajesManager 
{
    private List<Integer> puntajes;
    private static PuntajesManager instance;

    private PuntajesManager() {
        puntajes = new ArrayList<>();
        leerPuntajes("src/TXT/puntajes.txt");
    }

    public static PuntajesManager getInstance() {
        if (instance == null) {
            instance = new PuntajesManager();
        }
        return instance;
    }

    public void agregarPuntaje(PuntajePartida puntaje) {
        puntajes.add(puntaje.getPuntaje());
        Collections.sort(puntajes, new ComparadorPuntajes<Integer>());
        guardarPuntajes("src/TXT/puntajes.txt");
        puntaje.reiniciarPuntaje();
    }

    public void mostrarPuntajes(JTextArea textArea) {
    	 for (int i = 0; i < puntajes.size(); i++) {
             textArea.append("N°" + (i + 1) + ": " + puntajes.get(i) + " Puntos.\n");
         }
    }

    private void leerPuntajes(String archivo) {
        try {
            BufferedReader br = new BufferedReader(new FileReader(archivo));
            String linea;
            while ((linea = br.readLine()) != null) {
                puntajes.add(Integer.parseInt(linea));
            }
            br.close();
        } catch (IOException e) {
            System.err.println("No se pudo leer el archivo de puntajes.");
        }
    }

    private void guardarPuntajes(String archivo) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(archivo));
            for (int puntaje : puntajes) {
                bw.write(Integer.toString(puntaje));
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.err.println("No se pudo guardar el archivo de puntajes.");
        }
    }
    
    /**
     * Clase anidada para comparar puntajes de mayor a menor.
     * @param <T> Tipo a comparar. No es necesario que sea generico.
     */
    private class ComparadorPuntajes<T extends Comparable<T>> implements Comparator<T>
    {
		@Override
		public int compare(T o1, T o2)
		{
			//invierto el resultado de compareTo para dar un orden de mayor a menor.
			return -o1.compareTo(o2);
		}
    	
    }
}
