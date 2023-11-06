package Objetivo;

import Entidades.Glaseado;
import GUI.ImagenesCelda;

public class ObjetivoGlaseado extends Objetivo
{

	public ObjetivoGlaseado(int cantidad, CentralObjetivos c, ImagenesCelda imagenes) 
	{
		super(cantidad, c, imagenes);

	}

	@Override
	public void seDetono(Glaseado g)
	{
		Cantidad--;
		
		if(Cantidad == 0 && !terminado)
		{
			central.notificarObjetivoCompletado(this);
		}
	}
}
