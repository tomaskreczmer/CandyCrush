package Entidades;

import Logica.Color;
import Logica.TableroDetonable;

/**
 * Clase que modela una gelatina capaz de ser desactivada, osea que puede ser detonada.
 */
public class GelatinaActivada extends Gelatina
{

	public GelatinaActivada(int f, int c, TableroDetonable t)
	{
		super(f, c, Color.GELATINA_ACTIVADA, t);
	}

	@Override
	public boolean puedeIntercambiar(Gelatina g)
	{
		return g.intercambiarCon(this);
	}

	@Override
	public boolean intercambiarCon(GelatinaActivada a)
	{
		return false;
	}

	@Override
	public boolean intercambiarCon(GelatinaDesactivada d)
	{
		return true;
	}
	
	public void detonar()
	{
		detonada = true;
		entidad_grafica.notificarse_detonacion();
		tablero.seDetono(this);
	}

}
