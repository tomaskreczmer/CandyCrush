package Entidades;

import GUI.ImagenesCelda;
import GUI.ImagenesJuego;
import Logica.Constantes;
import Logica.TableroDetonable;

/**
 * Modela el comportamiento de los Caramelos.
 *
 */
public class Caramelo extends Entidad {
	
	public Caramelo(int f, int c, Constantes.Color col, TableroDetonable t) {
		super(f, c, col, t);
	}
	
	// Implementación comportamiento para intercambiable
	public boolean es_posible_intercambiar(Entidad e) {
		return e.puede_recibir(this);
	}
	
	@Override
	public void detonar()
	{		
		if(!detonada)
		{
			detonada = true;
			entidad_grafica.notificarse_detonacion();
			tablero.detonarUnidad(this);
			tablero.seDetono(this);
		}
	}
	
	public boolean puede_recibir(Caramelo c) {
		return true;
	}
	
	public boolean puede_recibir(Glaseado g) {
		return false;
	}
	
	public boolean puede_recibir(Potenciador p) {
		return true;
	}
	
	// Implementación comportamiento para matchable
	public boolean machea(Entidad e) {
		return e.match_con(this);
	}
	
	public boolean match_con(Potenciador p) {
		return color==p.get_color();
	}
	
	public boolean match_con(Glaseado g) {
		return false;
	}
	
	public boolean match_con(Caramelo c) {
		return color==c.get_color();
	}

	@Override
	public boolean match_con(Envuelto e)
	{
		return color == e.get_color();
	}

	@Override
	public ImagenesCelda elegirImagenes(ImagenesJuego imagenesDelJuego)
	{
		return imagenesDelJuego.getImagenesCaramelo(color);
	}

	@Override
	public boolean esMismaRepresentacionQue(Representacion r) 
	{
		return r.mismaRepresentacion(this);
	}
	
	@Override
	public boolean mismaRepresentacion(Caramelo c)
	{
		return true;
	}
}
