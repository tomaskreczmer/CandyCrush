package Objetivo;

import Entidades.Envuelto;
import GUI.ImagenesCelda;

public class ObjetivoEnvuelto extends ObjetivoColorizado
{

	public ObjetivoEnvuelto(int cantidad, CentralObjetivos c, int color, ImagenesCelda imagenes)
	{
		super(cantidad, c, color, imagenes);
	}
	
	@Override
	public void seDetono(Envuelto e)
	{
		if(e.get_color() == Color && !terminado)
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
