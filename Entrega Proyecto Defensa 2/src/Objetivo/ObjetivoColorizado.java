package Objetivo;

import GUI.ImagenesCelda;
import GUI.ImagenesJuego;

public abstract class ObjetivoColorizado extends Objetivo
{
	protected int Color;	
	protected ImagenesJuego imagenes;

	public ObjetivoColorizado(int cantidad, CentralObjetivos c, int color, ImagenesCelda imagenes)
	{
		super(cantidad, c, imagenes);
		
		Color = color;		
	}

	public int getColor()
	{
		return Color;
	}
}
