package Entidades;

import Logica.Constantes;
import Logica.TableroDetonable;

/**
 * Modela el comportamiento de los Potenciadores.
 *
 */
public abstract class Potenciador extends Entidad {

	protected Potenciador(int f, int c, Constantes.Color col,String path, TableroDetonable t) {
		super(f, c, col, t);
	}

	@Override
	public boolean es_posible_intercambiar(Entidad e) {
		return e.puede_recibir(this);
	}

	@Override
	public boolean puede_recibir(Caramelo c) {
		return true; 
	}

	@Override
	public boolean puede_recibir(Glaseado g) {
		return false;
	}
	
	@Override
	public boolean puede_recibir(Potenciador p) {
		return true;
	}
	
	// Implementación comportamiento para matchable
	@Override
	public boolean machea(Entidad e) {
		return e.match_con(this);
	}
	
	@Override
	public boolean match_con(Potenciador p) {
		return color == p.color;
	}
	
	@Override
	public boolean match_con(Glaseado g) {
		// To DO: implementar la funcionalidad que chequea el match
		return false;
	}
	
	@Override
	public boolean match_con(Caramelo c) {
		// To DO: implementar la funcionalidad que chequea el match
		return color==c.get_color();
	}

}
