package Objetivo;

import Entidades.Caramelo;
import GUI.ImagenesCelda;

public class ObjetivoCaramelo extends ObjetivoColorizado
{

	public ObjetivoCaramelo(int cantidad, CentralObjetivos c, int color,ImagenesCelda imagenes) 
	{
		super(cantidad, c, color, imagenes);
	}
	
	@Override
	public void seDetono(Caramelo c)
	{
		if(c.get_color() == Color && !terminado)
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
