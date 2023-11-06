package Objetivo;

import Entidades.TDP1;
import GUI.ImagenesCelda;

public class ObjetivoTDP1 extends ObjetivoColorizado
{

	public ObjetivoTDP1(int cantidad, CentralObjetivos c, int color, ImagenesCelda imagenes) 
	{
		super(cantidad, c, color, imagenes);
	}

	@Override
	public void seDetono(TDP1 t)
	{
		if(t.get_color() == Color && !terminado)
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