package Entidades;

/**
 * Interfaz que define el comportamiento de las gelatinas a la hora de moverse sobre el tablero.
 */
public interface IGelatina
{
	/**
	 * Indica si la gelatina receptora del mensaje puede intercambiarse con la gelatina recibida
	 * por parametro.
	 * @param g Gelatina que se quiere intercambiar.
	 * @return Verdadero si el intercambio puede efectuarse, falso en caso contrario
	 */
	public boolean puedeIntercambiar(Gelatina g);
	
	/**
	 * Indica si la gelatina receptora del mensaje puede intercambiarse con una gelatina activada.
	 * @param a Gelatina activada que se quiere intercambiar.
	 * @return Verdadero si el intercambio puede efectuarse, falso en caso contrario
	 */
	public boolean intercambiarCon(GelatinaActivada a);
	
	/**
	 * Indica si la gelatina receptora del mensaje puede intercambiarse con una gelatina desactivada.
	 * @param d Gelatina desactivada que se quiere intercambiar.
	 * @return Verdadero si el intercambio puede efectuarse, falso en caso contrario
	 */
	public boolean intercambiarCon(GelatinaDesactivada d);
}
