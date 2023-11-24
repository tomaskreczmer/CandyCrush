package Entidades;

import GUI.ImagenesCelda;
import GUI.ImagenesJuego;
import Logica.Constantes;
import Logica.TableroDetonable;


/**
 * Modela el comportamiento de los Glaseados.
 *
 */

public class Glaseado extends Entidad {

	
	public Glaseado(int f, int c, TableroDetonable t) {
		super(f, c, Constantes.Color.SIN_COLOR, t);
	}
	
	@Override
	public boolean es_posible_intercambiar(Entidad e) {
		return false;
	}
	
	@Override
	public void detonar()
	{
		if(!detonada)
		{
			entidad_grafica.notificarse_detonacion();
			tablero.seDetono(this);
			detonada = true;
		}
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
	
	// Implementación comportamiento para matchable
	
	@Override
	public boolean machea(Entidad e) {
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
	public boolean match_con(Caramelo c) {
		return false;
	}
	
	public boolean puede_explotar_fila() {
		return false;
	}

	public boolean puede_explotar_columna() {
		return false;
	}
	public boolean puede_explotar_grupo() {
		return false;
	}

	@Override
	public boolean match_con(Envuelto e) {
		// TODO Auto-generated method stub
		return color==e.get_color();
	}

	@Override
	public ImagenesCelda elegirImagenes(ImagenesJuego imagenesDelJuego)
	{
		return imagenesDelJuego.getImagenesGlaseado();
	}
	
	@Override
	public boolean esMismaRepresentacionQue(Representacion r) 
	{
		return r.mismaRepresentacion(this);
	}
	
	@Override
	public boolean mismaRepresentacion(Glaseado c)
	{
		return true;
	}
}
