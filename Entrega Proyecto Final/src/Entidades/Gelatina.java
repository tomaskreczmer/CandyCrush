package Entidades;

import GUI.ImagenesCelda;
import GUI.ImagenesJuego;
import Logica.Constantes.Color;
import Logica.TableroDetonable;


/**
 * Clase abstracta que modela una gelatina.
 */

public class Gelatina extends Modificador
{
	
	public Gelatina(int f, int c, TableroDetonable t) {
		super(f, c, Color.GELATINA, t);
	}
	
	public void detonar()
	{
		detonada = true;
		entidad_grafica.notificarse_detonacion();
		tablero.seDetono(this);
	}

	@Override
	public ImagenesCelda elegirImagenes(ImagenesJuego imagenesDelJuego) 
	{
		return imagenesDelJuego.getImagenesGelatina();
	}

	
	@Override
	public void cambiarPosicionLogica(int nf, int nc) 
	{
		
	}

	public boolean es_posible_intercambiar(Entidad e) {
		return false;
	}


	@Override
	public boolean puede_recibir(Caramelo c) {
		return false;
	}

	@Override
	public boolean puede_recibir(Glaseado g) {
		return false;
	}


	@Override
	public boolean puede_recibir(Potenciador p) {
		return false;
	}


	@Override
	public boolean machea(Entidad e) {
		return false;
	}


	@Override
	public boolean match_con(Caramelo c) {
		return false;
	}


	@Override
	public boolean match_con(Potenciador p) {
		return false;
	}


	@Override
	public boolean match_con(Glaseado g) {
		return false;
	}

	@Override
	public boolean match_con(Envuelto e) {
		return false;
	}
	
	@Override
	public boolean esMismaRepresentacionQue(Representacion r) 
	{
		return r.mismaRepresentacion(this);
	}
	
	@Override
	public boolean mismaRepresentacion(Gelatina c)
	{
		return true;
	}
}
