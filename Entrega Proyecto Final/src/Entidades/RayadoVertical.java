package Entidades;

import GUI.ImagenesCelda;
import GUI.ImagenesJuego;
import Logica.Constantes;
import Logica.TableroDetonable;

public class RayadoVertical extends Rayado
{

	public RayadoVertical(int f, int c, Constantes.Color col, TableroDetonable t)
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

	@Override
	public ImagenesCelda elegirImagenes(ImagenesJuego imagenesDelJuego) 
	{
		return imagenesDelJuego.getImagenesRayadoVertical(color);
	}
	
	@Override
	public boolean esMismaRepresentacionQue(Representacion r) 
	{
		return r.mismaRepresentacion(this);
	}
	
	@Override
	public boolean mismaRepresentacion(RayadoVertical c)
	{
		return true;
	}
}
