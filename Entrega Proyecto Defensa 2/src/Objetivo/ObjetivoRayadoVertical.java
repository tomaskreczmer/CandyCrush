package Objetivo;

import Entidades.RayadoVertical;
import GUI.ImagenesCelda;

public class ObjetivoRayadoVertical extends ObjetivoColorizado
{

	public ObjetivoRayadoVertical(int cantidad, CentralObjetivos c, int color, ImagenesCelda imagenes)
	{
		super(cantidad, c, color, imagenes);
	}

	@Override
	public void seDetono(RayadoVertical r)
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
