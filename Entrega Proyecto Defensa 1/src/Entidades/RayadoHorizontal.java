package Entidades;

import Logica.TableroDetonable;

public class RayadoHorizontal extends Rayado
{

	public RayadoHorizontal(int f, int c, int col, TableroDetonable t)
	{
		super(f, c, col, "horizontal/", t);
	}

	@Override
	public void detonar()
	{
		if(!detonada)
		{
			detonada = true;
			entidad_grafica.notificarse_detonacion();
			tablero.detonarColumna(this);			
			tablero.seDetono(this);
		}		
	}
}
