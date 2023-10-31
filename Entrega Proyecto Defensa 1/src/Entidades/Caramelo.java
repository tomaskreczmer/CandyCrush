package Entidades;

import Logica.TableroDetonable;

/**
 * Modela el comportamiento de los Caramelos.
 *
 */
public class Caramelo extends Entidad {
	
	public Caramelo(int f, int c, int col, TableroDetonable t) {
		super(f, c, col, "/caramelos/", t);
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
		// To DO: implementar la funcionalidad que chequea el match
		return color==p.get_color() || color == p.color - 10;
	}
	
	public boolean match_con(Glaseado g) {
		// To DO: implementar la funcionalidad que chequea el match
		return false;
	}
	
	public boolean match_con(Caramelo c) {
		// To DO: implementar la funcionalidad que chequea el match
		return color==c.get_color();
	}

	@Override
	public boolean match_con(Envuelto e)
	{
		return color == e.get_color();
	}
}
