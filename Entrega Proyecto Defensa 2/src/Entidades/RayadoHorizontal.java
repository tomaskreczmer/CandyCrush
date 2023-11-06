package Entidades;

import GUI.ImagenesCelda;
import GUI.ImagenesJuego;
import Logica.TableroDetonable;

public class RayadoHorizontal extends Rayado
{

	public RayadoHorizontal(int f, int c, int col, TableroDetonable t)
	{
		super(f, c, col, "horizontal/", t);
		DEBUG_NAME = "rayado horizontal";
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
}
