package Entidades;

import GUI.ImagenesCelda;
import GUI.ImagenesJuego;
import Logica.Constantes;
import Logica.TableroDetonable;

public class RayadoHorizontal extends Rayado
{

	public RayadoHorizontal(int f, int c, Constantes.Color col, TableroDetonable t)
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

	@Override
	public ImagenesCelda elegirImagenes(ImagenesJuego imagenesDelJuego)
	{
		return imagenesDelJuego.getImagenesRayadoHorizontal(color);
	}
	
	@Override
	public boolean esMismaRepresentacionQue(Representacion r) 
	{
		return r.mismaRepresentacion(this);
	}
	
	@Override
	public boolean mismaRepresentacion(RayadoHorizontal c)
	{
		return true;
	}
}
