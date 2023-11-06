package Objetivo;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

import javax.swing.JLabel;

import Entidades.*;
import GUI.ImagenesJuego;
import GUI.PartidaGrafica;
import Logica.Nivel;
import Logica.ObservadorDeDetonacion;

public class CentralObjetivos implements ObservadorDeDetonacion
{
	private PartidaGrafica objetivoGrafico;
	
	//lista para eliminar objetivos, si no existe esta lista tira concurrent modification a la hora de eliminar objetivos.
	private LinkedList<Objetivo> aEliminar;
	private Map<Objetivo , JLabel> mapeo;
	private int numeroNivel;
	private Nivel Nivel;
	private ImagenesJuego imagenesJuego;
	
	public CentralObjetivos(int iNivel, Nivel nivel, ImagenesJuego imagenes)
	{
		imagenesJuego = imagenes;
		aEliminar = new LinkedList<Objetivo>();
		numeroNivel = iNivel;
		Nivel = nivel;
		mapeo = new HashMap<Objetivo , JLabel>();
	}
	
	public void setPartidaGrafica(PartidaGrafica p)
	{
		objetivoGrafico = p;
		cargarObjetivos(numeroNivel);
	}
	
	@SuppressWarnings("unused")
	public void notificarObjetivoCompletado(Objetivo o)
	{
		boolean seElimino = false;
		Entry<Objetivo , JLabel> entrada = null;
		
		for(Entry<Objetivo , JLabel> e : mapeo.entrySet())
		{
			if(e.getKey() == o)
			{
				entrada = e;
				objetivoGrafico.eliminarLabel(e.getValue());
				aEliminar.add(o);
				seElimino = true;
				break;
			}
		}		
	}

	private void cargarObjetivos(int nivel)
	{
		try
		{
			File archivo = new File("src/TXT/Objetivos/" + nivel + ".txt");
			Scanner scanner = new Scanner(archivo);		
			scanner.useDelimiter("//OBJETIVOS");
			scanner.next();
			scanner.nextLine();
			String leido = scanner.nextLine().replaceAll("(\n|\r)", "").trim();
			
			int cantidad;
			int color = 0;
			
			while(leido.compareTo("//OBJETIVOS") != 0)
			{
				//si el primer caracter es color es un objetivo colorizado.
				if(Character.isDigit(leido.charAt(0)))
				{
					color = Character.getNumericValue(leido.charAt(0));
					String sCantidad = leido.substring(4);
					cantidad = Integer.valueOf(sCantidad);
					
					switch(leido.charAt(2))
					{
						case('C'):
							añadirObjetivo(new ObjetivoCaramelo(cantidad, this, color, imagenesJuego.getImagenesCaramelo(color)));
						break;
						case('H'):
							añadirObjetivo(new ObjetivoRayadoHorizontal(cantidad, this, color, imagenesJuego.getImagenesRayadoHorizontal(color)));
						break;
						case('V'):
							añadirObjetivo(new ObjetivoRayadoVertical(cantidad, this, color, imagenesJuego.getImagenesRayadoVertical(color)));
						break;
						case('U'):
							añadirObjetivo(new ObjetivoTDP1(cantidad, this, color, imagenesJuego.getImagenesTDP1(color)));
						break;
						case('E'):
							añadirObjetivo(new ObjetivoEnvuelto(cantidad, this, color, imagenesJuego.getImagenesEnvuelto(color)));
						break;
					}
				}
				else
				{
					String sCantidad = leido.substring(2);
					cantidad = Integer.valueOf(sCantidad);
					
					switch(leido.charAt(0))
					{
						case('g'):
							añadirObjetivo(new ObjetivoGelatina(cantidad, this, imagenesJuego.getImagenesGelatina()));
						break;
						case('G'):
							añadirObjetivo(new ObjetivoGlaseado(cantidad, this, imagenesJuego.getImagenesGlaseado()));
						break;
						case('D'):
							añadirObjetivo(new ObjetivoTDP2(cantidad, this, imagenesJuego.getImagenesTDP2()));
						break;
					}
				}		
				
				leido = scanner.nextLine().replaceAll("(\n|\r)", "").trim();
			}
			
			scanner.close();
		}
		catch (FileNotFoundException e)
		{
			System.err.println("no se encuentra el archivo: " + "src/TXT/Objetivos/" + nivel + ".txt");
		}		
	}

	private void añadirObjetivo(Objetivo o)
	{
		JLabel label = objetivoGrafico.crearLabel(o);
		mapeo.put(o, label);
		
	}
	
	private void checkFinalizacion()
	{
		for(Objetivo o : aEliminar)
		{
			mapeo.remove(o);
			
			if(mapeo.size() == 0)
			{
				Nivel.notificarObjetivosCompletados();
				break;
			}
		}
	}

	@Override
	public void seDetono(Caramelo c)
	{
		for(Entry<Objetivo , JLabel> entrada : mapeo.entrySet())
		{
			entrada.getKey().seDetono(c);
			entrada.getValue().setText(objetivoGrafico.spacing + entrada.getKey().getCantidad());
			
			//pone fin al bucle si se llego a completar los objetivos.
			if(aEliminar.size() == mapeo.size())
			{
				break;
			}
		}
		
		checkFinalizacion();
	}

	@Override
	public void seDetono(RayadoHorizontal r) 
	{
		for(Entry<Objetivo , JLabel> entrada : mapeo.entrySet())
		{
			entrada.getKey().seDetono(r);
			entrada.getValue().setText(objetivoGrafico.spacing + entrada.getKey().getCantidad());
			
			//pone fin al bucle si se llego a completar los objetivos.
			if(aEliminar.size() == mapeo.size())
			{
				break;
			}
		}
		
		checkFinalizacion();
	}

	@Override
	public void seDetono(RayadoVertical r) 
	{
		for(Entry<Objetivo , JLabel> entrada : mapeo.entrySet())
		{
			entrada.getKey().seDetono(r);
			entrada.getValue().setText(objetivoGrafico.spacing + entrada.getKey().getCantidad());
			
			//pone fin al bucle si se llego a completar los objetivos.
			if(aEliminar.size() == mapeo.size())
			{
				break;
			}
		}
		
		checkFinalizacion();
	}

	@Override
	public void seDetono(Envuelto e) 
	{
		for(Entry<Objetivo , JLabel> entrada : mapeo.entrySet())
		{
			entrada.getKey().seDetono(e);
			entrada.getValue().setText(objetivoGrafico.spacing + entrada.getKey().getCantidad());
			
			//pone fin al bucle si se llego a completar los objetivos.
			if(aEliminar.size() == mapeo.size())
			{
				break;
			}
		}
		
		checkFinalizacion();
	}

	@Override
	public void seDetono(Gelatina g) 
	{
		for(Entry<Objetivo , JLabel> entrada : mapeo.entrySet())
		{
			entrada.getKey().seDetono(g);
			entrada.getValue().setText(objetivoGrafico.spacing + entrada.getKey().getCantidad());
			
			//pone fin al bucle si se llego a completar los objetivos.
			if(aEliminar.size() == mapeo.size())
			{
				break;
			}
		}
		
		checkFinalizacion();		
	}

	@Override
	public void seDetono(TDP1 t) 
	{
		for(Entry<Objetivo , JLabel> entrada : mapeo.entrySet())
		{
			entrada.getKey().seDetono(t);
			entrada.getValue().setText(objetivoGrafico.spacing + entrada.getKey().getCantidad());
			
			//pone fin al bucle si se llego a completar los objetivos.
			if(aEliminar.size() == mapeo.size())
			{
				break;
			}
		}
		
		checkFinalizacion();
	}

	@Override
	public void seDetono(TDP2 t)
	{
		for(Entry<Objetivo , JLabel> entrada : mapeo.entrySet())
		{
			entrada.getKey().seDetono(t);
			entrada.getValue().setText(objetivoGrafico.spacing + entrada.getKey().getCantidad());
			
			//pone fin al bucle si se llego a completar los objetivos.
			if(aEliminar.size() == mapeo.size())
			{
				break;
			}
		}
		
		checkFinalizacion();
	}

	@Override
	public void seDetono(Glaseado g) 
	{
		for(Entry<Objetivo , JLabel> entrada : mapeo.entrySet())
		{
			entrada.getKey().seDetono(g);
			entrada.getValue().setText(objetivoGrafico.spacing + entrada.getKey().getCantidad());
			
			//pone fin al bucle si se llego a completar los objetivos.
			if(aEliminar.size() == mapeo.size())
			{
				break;
			}
		}
		
		checkFinalizacion();
	}

}
