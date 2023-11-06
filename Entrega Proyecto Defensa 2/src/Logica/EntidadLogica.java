package Logica;

import GUI.ImagenesCelda;
import GUI.ImagenesJuego;

/**
 * Define los mensaje posibles de solicitar por sobre las entidades lógicas de la aplicación.
 *
 */
public interface EntidadLogica {
	/**
	 * Obtiene la fila en la que se ubica la entidad lógica.
	 * @return el valor de la fila.
	 */
	public int get_fila();
	/**
	 * Obtiene la columna en la que se ubica la entidad lógica.
	 * @return el valor de la columna.
	 */
	public int get_columna();
	
	public boolean estaDetonada();
	
	public boolean estaEnfocada();	
	
	public ImagenesCelda elegirImagenes(ImagenesJuego imagenesDelJuego);
	
	public String debug_name();

}
