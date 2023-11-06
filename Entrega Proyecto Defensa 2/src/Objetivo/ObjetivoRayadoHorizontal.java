package Objetivo;

import Entidades.RayadoHorizontal;
import GUI.ImagenesCelda;

public class ObjetivoRayadoHorizontal extends ObjetivoColorizado
{

	public ObjetivoRayadoHorizontal(int cantidad, CentralObjetivos c, int color, ImagenesCelda imagenes) 
	{
		super(cantidad, c, color, imagenes);
	}

	@Override
	public void seDetono(RayadoHorizontal r)
	{
		if(r.get_color() == Color && !terminado)
		{
			Cantidad--;
		}
		
		if(Cantidad == 0)
		{
			terminado = true;
			central.notificarObjetivoCompletado(this);
		}
	}
}
