package Entidades;

import GUI.ImagenesCelda;
import GUI.ImagenesJuego;
import Logica.Constantes;

public interface Representacion 
{
	public ImagenesCelda elegirImagenes(ImagenesJuego imagenesDelJuego);
	public boolean esMismaRepresentacionQue(Representacion r);	
	public Constantes.Color get_color();

	public boolean mismaRepresentacion(Caramelo c);
	public boolean mismaRepresentacion(Envuelto c);
	public boolean mismaRepresentacion(Gelatina c);
	public boolean mismaRepresentacion(Glaseado c);
	public boolean mismaRepresentacion(RayadoVertical c);
	public boolean mismaRepresentacion(RayadoHorizontal c);
	public boolean mismaRepresentacion(TDP2 c);
	public boolean mismaRepresentacion(TDP1 c);
}
