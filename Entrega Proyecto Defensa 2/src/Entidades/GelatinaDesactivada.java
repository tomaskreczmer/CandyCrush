package Entidades;

import GUI.ImagenesCelda;
import GUI.ImagenesJuego;
import Logica.Color;
import Logica.TableroDetonable;

/**
 * Clase que modela una gelatina esta desactivada, osea una gelatina que fue explotada o que no fue generada al comienzo del nivel.
 */
public class GelatinaDesactivada extends Gelatina
{

	public GelatinaDesactivada(int f, int c, TableroDetonable t)
	{
		super(f, c, Color.GELATINA_DESACTIVADA, t);
	}
	
	@Override
	public void detonar()
	{
		
	}
	
	@Override
	public void cambiar_posicion(int nf, int nc)
	{
		fila = nf;
		columna = nc;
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
		return false;
	}

	@Override
	public ImagenesCelda elegirImagenes(ImagenesJuego imagenesDelJuego) 
	{
		return imagenesDelJuego.getImagenesTransparente();
	}
}
