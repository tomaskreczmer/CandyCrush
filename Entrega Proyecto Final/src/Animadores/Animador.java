package Animadores;

import GUI.Celda;

/**
 * Define las operaciones esperables por sobre un elemento Animador.
 * Un animador podrá llevar adelante la animación de movimiento o de cambio de estado, de una entidad.
 *
 */
public interface Animador
{
	/**
	 * Obtiene la celda que se animará.
	 * @return Retorna la celda obtenida.
	 */
	public Celda get_celda_asociada();
	
	/**
	 * Inicia el comportamiento asociado con la animación.
	 */
	public void comenzar_animacion();
	
	public void pausarAnimacion();
	
	public void reanudarAnimacion();
	
	/**
	 * Consulta si dado un animador parametrizado que es recibido por parametro es de mismo tipo que el animador que recibe el mensaje.
	 * @param e Animador a comparar.
	 * @return Verdadero si son del mismo tipo de animador, falso en caso contrario.
	 */
	public boolean esMismoTipo(Animador e);
		
	/**
	 * Consulta si es del mismo tipo con un animador de cascada.
	 * @param a Animador a comparar.
	 * @return Verdadero si el animador que recibe el mensaje es de tipo animador cascada.
	 */
	public boolean mismoTipo(AnimadorCascada a);
	
	/**
	 * Consulta si es del mismo tipo con un animador de cambio de estado.
	 * @param a Animador a comparar.
	 * @return Verdadero si el animador que recibe el mensaje es de tipo cambio de estado.
	 */
	public boolean mismoTipo(AnimadorCambioEstado a);
	
	/**
	 * Consulta si es del mismo tipo con un animador de detonacion.
	 * @param a Animador a comparar.
	 * @return Verdadero si el animador que recibe el mensaje es de tipo animador de detonacion.
	 */
	public boolean mismoTipo(AnimadorDetonacion a);
	
	/**
	 * Consulta si es del mismo tipo con un animador de intercambio.
	 * @param a Animador a comparar.
	 * @return Verdadero si el animador que recibe el mensaje es de tipo animador de intercambio.
	 */
	public boolean mismoTipo(AnimadorIntercambio a);	
	
	public boolean mismoTipo(AnimadorInicioNivel a);	

	public boolean mismoTipo(AnimadorAparecer a);	

}
