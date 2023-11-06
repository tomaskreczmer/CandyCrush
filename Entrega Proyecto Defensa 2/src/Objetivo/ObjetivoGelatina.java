package Objetivo;

import Entidades.Gelatina;
import GUI.ImagenesCelda;

public class ObjetivoGelatina extends Objetivo
{

	public ObjetivoGelatina(int cantidad, CentralObjetivos c, ImagenesCelda imagenes) 
	{
		super(cantidad, c, imagenes);
	}
	
	@Override
	public void seDetono(Gelatina g)
	{
		Cantidad--;
		
		if(Cantidad == 0 && !terminado)
		{
			central.notificarObjetivoCompletado(this);
		}
	}

}
