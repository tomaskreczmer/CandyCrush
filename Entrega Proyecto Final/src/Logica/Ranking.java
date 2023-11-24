package Logica;

import java.io.*;
import java.util.*;
import javax.swing.JTextArea;




public class Ranking 
{
	private class Puntaje
	{
		private String nombre;
		private int puntos;
		
		public Puntaje(String nombre, int puntos)
		{
			this.nombre = nombre;
			this.puntos = puntos;
		}
		
		public String getNombre()
		{
			return nombre;
		}
		
		public int getPuntos()
		{
			return puntos;
		}
	}
	
	private class ComparadorPuntaje implements Comparator<Puntaje>
	{
		@Override
		public int compare(Puntaje o1, Puntaje o2) 
		{
			return -(o1.getPuntos() - o2.getPuntos());
		}		
	}
	
    private Puntaje[] puntajes;
    private static String nombreJugador = "";
    
    private static Ranking instance;
    
    private static final int CANTIDAD_PUNTAJES = 5;

    private Ranking() 
    {
        puntajes = new Puntaje[CANTIDAD_PUNTAJES + 1];
        
        leerPuntajes("src/TXT/puntajes.txt");
    }

    public static Ranking getInstance() 
    {
        if (instance == null) 
        {
            instance = new Ranking();
        }
        
        return instance;
    }
    
    public void setNombreJugador(String nombre)
    {
    	nombreJugador = nombre;
    }
    
    public void agregarPuntaje(PuntajePartida puntaje) 
    {
        puntajes[CANTIDAD_PUNTAJES] = new Puntaje(nombreJugador, puntaje.getPuntaje());
        
        Arrays.sort(puntajes, new ComparadorPuntaje());
        
        guardarPuntajes("src/TXT/puntajes.txt");
        
        puntaje.reiniciarPuntaje();
    }

    public void mostrarPuntajes(JTextArea textArea) 
    {
    	 for (int i = 0; i < CANTIDAD_PUNTAJES && puntajes[i].getPuntos() != -1; i++) 
    	 {
    		 textArea.append(puntajes[i].getNombre() + ": " + puntajes[i].getPuntos() + " Puntos.\n");
         }
    }

	private void leerPuntajes(String archivo)
    {
        try 
        {
            @SuppressWarnings("resource")
			BufferedReader reader = new BufferedReader(new FileReader(archivo));
            String linea = reader.readLine();
            
            int i;
            for(i = 0; linea != null; i++)
            {
            	 String[] partes = linea.split(" ", 2);

                 // Verificar si hay al menos dos partes (nickname y puntaje)
                 if (partes.length == 2) {
                     String nickname = partes[0];
                     int puntaje = Integer.parseInt(partes[1]);
                     puntajes[i] = new Puntaje(nickname, puntaje);
                  }            	
            	
            	linea = reader.readLine();
            }

            while(i < 5)
            {
            	puntajes[i] = new Puntaje("", -1);
            	i++;
            }
            
            reader.close();
        }
        catch (FileNotFoundException e) 
        {
            System.err.println("No se pudo leer el archivo de puntajes.");
        } 
        catch (IOException e)
        {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }

    private void guardarPuntajes(String archivo)
    {
        try 
        {
            BufferedWriter bw = new BufferedWriter(new FileWriter(archivo));
            
            for(int i = 0; i < CANTIDAD_PUNTAJES; i++)
            {
            	if(puntajes[i].getPuntos() != -1)
            	{
            		bw.write(puntajes[i].getNombre().replaceAll("\\s", "") + " " +  Integer.toString(puntajes[i].getPuntos()));
                    bw.newLine();
            	}
            }
            
            bw.close();
        } 
        catch (IOException e)
        {
            System.err.println("No se pudo guardar el archivo de puntajes.");
        }
    }
}
