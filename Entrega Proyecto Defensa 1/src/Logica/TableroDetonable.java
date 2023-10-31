package Logica;

import Entidades.Entidad;
import Entidades.TDP2;

/**
 * Interfaz que define las primitivas de un tablero capaz de detonar.
 */
public interface TableroDetonable extends ObservadorDeDetonacion
{
	/**
	 * Permite al tablero detonar una unica entidad.
	 * @param e Entidad a detonar.
	 */
	public void detonarUnidad(Entidad e);

	/**
	 * Permite al tablero detonar toda una fila.
	 * @param e Entidad que detona la fila.
	 */
	public void detonarFila(Entidad e);
	
	/**
	 * Permite al tablero detonar toda una columna.
	 * @param e Entidad que detona la columna;
	 */
	public void detonarColumna(Entidad e);
	
	/**
	 * Permite al tablero detonar alrededor de la entidad recibida por parametro con una distancia tamben recibida por parametro.
	 * @param e La entidad que detona a su alrededor.
	 * @param distancia Distancia de la detonacion.
	 */
	public void detonarAlrededor(Entidad e, int distancia);
	
	/**
	 * se le notifica al tablero que un tdp-2 pasado por parametro ha terminado su temporizador.
	 * @param t
	 */
	public void explotarTDP2(TDP2 t);
}
