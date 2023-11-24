package Animadores;

import GUI.Celda;

/**
 * Interfaz que define el comportamiento a la hora de animar entidades sobre una ventana.
 * 
 */
public interface AnimadorDeEntidades
{	
	/**
	 * Indica que la celda parametrizada debe ser animada a partir de una detonacion.
	 * La animación será encolada para efectivizarse en el futuro, a la espera de que las animaciones solicitadas previamente.
	 * @param c Celda que debe animarse, en relación a la imagen actual que la representa.
	 */
	public void animar_detonacion(Celda c);
	
	/**
	 * Indica que la celda parametrizada debe ser animada a partir de un intercambio.
	 * La animación será encolada para efectivizarse en el futuro, a la espera de que las animaciones solicitadas previamente.
	 * @param c Celda que debe animarse, en relación a la imagen actual que la representa.
	 */
	public void animar_intercambio(Celda c);
	
	/**
	 * Indica que la celda parametrizada debe ser animada a partir de un cambio de estado.
	 * La animación será encolada para efectivizarse en el futuro, a la espera de que las animaciones solicitadas previamente.
	 * @param c Celda que debe animarse, en relación a la imagen actual que la representa.
	 */
	public void animar_cambio_estado(Celda c);

	/**
	 * Indica que la celda parametrizada debe ser animada a partir de una cascada.
	 * La animación será lanzada de inmediato, siempre que no existan animaciones en progreso sobre c.
	 * La animación será encolada para efectivizarse en el futuro, a la espera de que las animaciones solicitadas previamente sobre c
	 * se realicen primero.
	 * @param c Celda que debe animarse, en relación a la posición que ubica la JLabel y la ubicación indicada por la entidad lógica
	 * referenciada por c.
	 */
	public void animar_cascada(Celda c);

	public void animarInicioNivel(Celda c);
	
	public void animarAparecerCelda(Celda c);

}
