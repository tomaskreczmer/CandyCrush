package Objetivo;

import java.awt.image.BufferedImage;
import Entidades.*;
import GUI.ImagenesJuego;

/**
 * Modela la clase Objetivo. Se espera que el mismo permita observar los objetivos esperados.
 * Permite ir reduciendo los objetivos a medida que se explotan las entidades.
 */
public class Objetivo
{
	private CentralObjetivos central;
	private int Cantidad;
	private int sizeLabel = 30;
	private boolean terminado = false;
	private Representacion representacion;
		
	public Objetivo(int cantidad, CentralObjetivos c, Representacion r)
	{
		central = c;
		Cantidad = cantidad;
		representacion = r;
	}
	
	public boolean estaCompletado()
	{
		return Cantidad <= 0;
	}
	
	public int getSize()
	{
		return sizeLabel;
	}
	
	public int getCantidad()
	{
		return Cantidad;
	}
	
	public BufferedImage getImagenObjetivo(ImagenesJuego imagees)
	{
		return representacion.elegirImagenes(imagees).getImagenDesenfocada();
	}
	
	public void seDetono(Entidad entidad)
	{
		boolean esMismaRepresentacion = entidad.esMismaRepresentacionQue(representacion);
		boolean esMismoColor = entidad.get_color() == representacion.get_color();
		
		if(esMismaRepresentacion && esMismoColor && !terminado)
		{
			Cantidad--;
			central.notificarActualizacionObjetivo(this);
			
			if(Cantidad <= 0)
			{
				terminado = true;
				central.notificarObjetivoCompletado(this);
			}
		}
	}
}
