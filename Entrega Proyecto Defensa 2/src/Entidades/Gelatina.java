package Entidades;

import Logica.TableroDetonable;


/**
 * Clase abstracta que modela una gelatina.
 */

public abstract class Gelatina extends Entidad implements IGelatina
{
	
	public Gelatina(int f, int c, int col, TableroDetonable t) {
		super(f, c, col, t);
		DEBUG_NAME = "gelatina";
	}

	
	@Override
	public void cambiar_posicion(int nf, int nc) {
		fila = nf;
		columna = nc;
		entidad_grafica.notificarse_cambio_posicion();
	}
	
	public void detonar()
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
}
