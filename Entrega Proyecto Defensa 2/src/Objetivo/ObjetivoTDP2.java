package Objetivo;

import Entidades.TDP2;
import GUI.ImagenesCelda;

public class ObjetivoTDP2 extends Objetivo
{

	public ObjetivoTDP2(int cantidad, CentralObjetivos c, ImagenesCelda imagenes) 
	{
		super(cantidad, c, imagenes);
	}

	@Override
	public void seDetono(TDP2 t)
	{
		Cantidad--;
		
		if(Cantidad == 0 && !terminado)
		{
			central.notificarObjetivoCompletado(this);
		}
	}
}
