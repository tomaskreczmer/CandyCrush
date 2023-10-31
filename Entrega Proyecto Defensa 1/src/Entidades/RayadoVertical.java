package Entidades;

import Logica.TableroDetonable;

public class RayadoVertical extends Rayado
{

	public RayadoVertical(int f, int c, int col, TableroDetonable t)
	{
		super(f, c, col, "vertical/", t);
	}
	
	@Override
	public void detonar()
	{
		if(!detonada)
		{
			detonada = true;
			entidad_grafica.notificarse_detonacion();
			tablero.detonarFila(this);			
			tablero.seDetono(this);
		}
	}
}
