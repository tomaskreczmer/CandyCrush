package Logica;

/**
 * Interfaz que define el comportamiento de un tablero capaz de interaccionar con un jugador.
 * 
 */
public interface TableroInteraccionable
{
	/**
	 * El tablero movera la entidad enfocada segun la direccion pasada por parametro.
	 * @param d Direccion a la que se quiere mover.
	 */
	public void moverPosicionEnfocada(Constantes.Direccion d);

	/**
	 * Se intercambian las entidades que esta enfocada y la inmediatamente al lado segun una direccion pasada por parametro.
	 * @param d Direccion a la que se quiere intercambiar.
	 */
	public void intercambiar(Constantes.Direccion d);
	
	public void ejecutarSiguienteCascada();
		
	public void notificarAnimacionesTerminadas();
}
