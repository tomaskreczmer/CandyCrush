package Animadores;

import java.util.LinkedList;
import java.util.Queue;

import GUI.Celda;
import GUI.VentanaPrincipal;
import Logica.ObjetoPausable;
import Logica.Pausador;

/**
 * Modela el manager de animaciones requerido para efectivizar las mismas en función al orden en el que fueron solicitadas desde la ventana.
 * Ante cada nueva animación solicitada por ventana y que se debe realizar por sobre una celda, se encarga de efectivizar estas animaciones 
 * en el orden que corresponda a su arriba (FIFO).
 * Permite que dos o más animaciones por sobre una misma celda se realicen efectivamente en orden secuencial, sin solapamientos.
 * Las animaciones entre entidades diferentes se resolverán, recurrentemente, considerando que algunos animadores se efectivizarán mediante Threads.
 *
 */
public class CentralAnimaciones implements ManejadorAnimaciones, AnimadorDeEntidades, ObjetoPausable
{
	protected VentanaPrincipal ventana;
	protected Queue<Animador> colaAnimaciones;
	protected int size_label;
	protected boolean considerarFinHistoria;
		
	protected Queue<Animador> animacionesEnEjecucion;
	
	private int cantidadDeDetonaciones = 0;
	
	private int cantidadAnimacionesInicio = 0;
	
	public CentralAnimaciones(VentanaPrincipal v)
	{
		Pausador.agregarObjeto(this);
		ventana = v;
		colaAnimaciones = new LinkedList<Animador>();
		
		considerarFinHistoria = false;
		animacionesEnEjecucion = new LinkedList<Animador>();		
	}
	
	@Override
	public synchronized void animar_cascada(Celda c)
	{
		Animador animador = new AnimadorCascada(this, 0, 25, c);
		
		agregar(animador);
	}
	
	/**
	 * Agrega la animacion a la cola correspondiente, si es del mismo tipo que la que se esta ejecutando actualmente es inmediatamente iniciada.
	 * @param animador Animador para agregar a la cola de animaciones.
	 */
	private synchronized void agregar(Animador animador)
	{	
		
		if(considerarFinHistoria)
		{
			if(animacionesEnEjecucion.isEmpty())
			{
				animacionesEnEjecucion.add(animador);
				animador.comenzar_animacion();
			}
			else
			{
				colaAnimaciones.add(animador);
			}			
		}
		else
		{
			if(animacionesEnEjecucion.isEmpty())
			{
				animacionesEnEjecucion.add(animador);
				animador.comenzar_animacion();
			}
			else
			{			
				if(animacionesEnEjecucion.peek().esMismoTipo(animador))
				{			
					animacionesEnEjecucion.add(animador);
					animador.comenzar_animacion();
				}
				else
				{				
					colaAnimaciones.add(animador);
				}
			}			
		}
	}
	
	@Override
	public synchronized void animar_cambio_estado(Celda c)
	{
		Animador animador = new AnimadorCambioEstado(this, c);
		animador.comenzar_animacion();
	}
	
	public synchronized void animarAparecerCelda(Celda c)
	{
		cantidadAnimacionesInicio++;
		new AnimadorAparecer(this, c).comenzar_animacion();
	}
	
	@Override
	public synchronized void animar_intercambio(Celda c)
	{
		Animador animador = new AnimadorIntercambio(this, 0, 35, c);
		
		agregar(animador);

	}
	
	@Override
	public synchronized void animarInicioNivel(Celda c)
	{
		cantidadAnimacionesInicio++;
		new AnimadorInicioNivel(this, 35, c, 5, 1).comenzar_animacion();
	}
	
	@Override
	public synchronized void animar_detonacion(Celda c)
	{
		cantidadDeDetonaciones++;
		Animador animador = new AnimadorDetonacion(this, c);
		
		agregar(animador);

	}

	@Override
	public synchronized void notificarse_finalizacion_animacion(AnimadorCambioEstado a)
	{		
	}
	
	/**
	 * Se ejecutaran las animaciones del mmismo tipo de forma concurrente, en la forma que fueron insertadas en la cola de animaciones.
	 * Si no hay animaciones para ejecutar se le solicitara al tablero logico que calcule la sguiente cascada.
	 */
	public synchronized void animarSiguienteTipo()
	{			
		Animador animador;
				
		if(!colaAnimaciones.isEmpty() && animacionesEnEjecucion.isEmpty())
		{
			considerarFinHistoria = false;
			
			animador = colaAnimaciones.poll();
			
			animacionesEnEjecucion.add(animador);
			animador.comenzar_animacion();
			
			if(cantidadDeDetonaciones == 0)
			{
				//ventana.mostrarEntidadesCreadas();
			}
			
			while(!colaAnimaciones.isEmpty() && animador.esMismoTipo(colaAnimaciones.peek()))
			{
				animador = colaAnimaciones.poll();
								
				animacionesEnEjecucion.add(animador);
				animador.comenzar_animacion();
			}
		}
		else
		{
			if(colaAnimaciones.isEmpty() && animacionesEnEjecucion.isEmpty())
			{
				new AnimadorVacio(200, this).comenzar_animacion();
			}			
		}
	}
	
	public void notificarseFinAnimaciones()
	{
		ventana.notificarse_animacion_finalizada();
	}

	@Override
	public synchronized void notificarse_finalizacion_animacion(AnimadorCascada a)
	{				
		animacionesEnEjecucion.poll();
		
		animarSiguienteTipo();
	}

	@Override
	public synchronized void notificarse_finalizacion_animacion(AnimadorDetonacion a)
	{						
		cantidadDeDetonaciones--;
		ventana.eliminar_entidad(a.get_celda_asociada());
				
		animacionesEnEjecucion.poll();
		
		animarSiguienteTipo();
	}

	@Override
	public synchronized void notificarse_finalizacion_animacion(AnimadorIntercambio a)
	{				
		animacionesEnEjecucion.poll();
		
		animarSiguienteTipo();
	}	
	
	@Override
	public synchronized void notificarse_finalizacion_animacion(AnimadorInicioNivel a)
	{
		cantidadAnimacionesInicio--;
		
		if(cantidadAnimacionesInicio == 0)
		{
			ventana.notificarAnimacionesInicioFinalizadas();
		}
	}
	

	@Override
	public synchronized void notificarse_finalizacion_animacion(AnimadorAparecer a)
	{
		cantidadAnimacionesInicio--;
		
		if(cantidadAnimacionesInicio == 0)
		{
			ventana.notificarAnimacionesInicioFinalizadas();
		}
	}

	
	
	
	public synchronized void notificarHistoria()
	{
		//considerarFinHistoria = true;
	}
	
	
	@Override
	public void pausar()
	{
		// TODO Auto-generated method stub
		
	}

	@Override
	public void reanudar()
	{
		// TODO Auto-generated method stub
		
	}

	
	
	
	//codigo para debug----------------------------------------------------------------------------------
	
		/*public void printColaEjecucion()
		{
			for(Animador a : animacionesEnEjecucion)
			{
				String tipo = "";
				
				if(a instanceof AnimadorDetonacion)
				{
					tipo = "Det";
				}
				
				if(a instanceof AnimadorCambioEstado)
				{
					tipo = "CEst";
				}
				
				if(a instanceof AnimadorCascada)
				{
					tipo = "Casc";
				}
				
				if(a instanceof AnimadorIntercambio)
				{
					tipo = "Inter";
				}
				
				if(a == null)
				{
					tipo = "Null";
				}
				
				System.out.print(tipo + " ");
			}
			
			System.out.println();
		}
		
		public void printColaAnimaciones()
		{
			for(Animador a : colaAnimaciones)
			{
				String tipo = "";
				
				if(a instanceof AnimadorDetonacion)
				{
					tipo = "Det";
				}
				
				if(a instanceof AnimadorCambioEstado)
				{
					tipo = "CEst";
				}
				
				if(a instanceof AnimadorCascada)
				{
					tipo = "Casc";
				}
				
				if(a instanceof AnimadorIntercambio)
				{
					tipo = "Inter";
				}
				
				if(a == null)
				{
					tipo = "Null";
				}
				
				System.out.print(tipo + " ");
			}
			
			System.out.println();
		}
		
		public void printColas()
		{
			System.out.print(colaAnimaciones.size() + " Animaciones: ");
			printColaAnimaciones();
			
			System.out.print(animacionesEnEjecucion.size() + " En ejecucion: ");
			printColaEjecucion();
		}*/	
}
