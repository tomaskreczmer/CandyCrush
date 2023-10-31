package Entidades;

import Logica.Color;
import Logica.TableroDetonable;

public class TDP1 extends Potenciador
{
	public TDP1(int f, int c, TableroDetonable t)
	{
		super(f, c, Color.TODOS, "/potenciadores/TDP1/", t);
	}

	@Override
	public boolean match_con(Envuelto e)
	{
		return true;
	}
	
	@Override
	public boolean machea(Entidad e)
	{
		return true;
	}
	
	public boolean esDetonableEnIntercambio()
	{
		return true;
	}
	
	@Override
	public void detonar()
	{
		if(!detonada)
		{
			detonada = true;
			entidad_grafica.notificarse_detonacion();
			tablero.detonarFila(this);
			tablero.detonarColumna(this);
			tablero.seDetono(this);
		}
	}
}
