package Entidades;

import GUI.ImagenesCelda;
import GUI.ImagenesJuego;
import Logica.TableroDetonable;

public class RayadoVertical extends Rayado
{

	public RayadoVertical(int f, int c, int col, TableroDetonable t)
	{
		super(f, c, col, "vertical/", t);
		DEBUG_NAME = "rayado vertical";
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
}
