package Logica;

import java.util.LinkedList;

public class Pausador
{
	private static LinkedList<ObjetoPausable> objetos;
	private boolean pausado = false;
	
	public Pausador()
	{
		objetos = new LinkedList<ObjetoPausable>();
	}

	public static void agregarObjeto(ObjetoPausable o)
	{
		if(o == null)
			errorNulo();
		
		objetos.add(o);
	}
	
	public void reiniciarEstado()
	{
		pausado = false;
	}

	public boolean estaPausado()
	{
		return pausado;
	}
	
	public static void eliminarObjeto(ObjetoPausable o)
	{
		if(o == null)
			errorNulo();
		
		boolean esta = objetos.remove(o);
		
		if(!esta)
			errorObjetoNoEsta();
	}
	
	private static void errorObjetoNoEsta()
	{
		System.err.println("objeto para eliminar no esta en la lista, no le des mucha importancia a este error es para optimizar cosas despues");
		new Exception().printStackTrace();
	}

	public void pausar()
	{
		if(!pausado)
		{
			pausado = true;
			
			for(ObjetoPausable o : objetos)
			{
				o.pausar();
			}
		}		
	}
	
	public void reanudar()
	{
		if(pausado)
		{
			pausado = false;
			
			for(ObjetoPausable o : objetos)
			{
				o.reanudar();
			}
		}		
	}
	
	private static void errorNulo()
	{
		System.err.print("parametro nulo");
	}
}
