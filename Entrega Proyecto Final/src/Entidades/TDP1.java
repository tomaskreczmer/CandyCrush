package Entidades;

import GUI.ImagenesCelda;
import GUI.ImagenesJuego;
import Logica.Constantes;
import Logica.TableroDetonable;

public class TDP1 extends Potenciador
{
	public TDP1(int f, int c, Constantes.Color color, TableroDetonable t)
	{
		super(f, c, color, "/potenciadores/TDP1/", t);
	}

	@Override
	public boolean match_con(Envuelto e)
	{
		return e.get_color() == color;
	}
	
	@Override
	public boolean machea(Entidad e)
	{
		return e.match_con(this);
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

	@Override
	public ImagenesCelda elegirImagenes(ImagenesJuego imagenesDelJuego) 
	{
		return imagenesDelJuego.getImagenesTDP1(color);
	}
	
	@Override
	public boolean esMismaRepresentacionQue(Representacion r) 
	{
		return r.mismaRepresentacion(this);
	}
	
	@Override
	public boolean mismaRepresentacion(TDP1 c)
	{
		return true;
	}
}
