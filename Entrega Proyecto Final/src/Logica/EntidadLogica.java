package Logica;

/**
 * Define los mensaje posibles de solicitar por sobre las entidades lógicas de la aplicación.
 *
 */
public interface EntidadLogica
{
	/**
	 * Obtiene la fila en la que se ubica la entidad lógica.
	 * @return el valor de la fila.
	 */
	public int getFila();
	/**
	 * Obtiene la columna en la que se ubica la entidad lógica.
	 * @return el valor de la columna.
	 */
	public int getColumna();
	
	public boolean estaDetonada();
	
	public boolean estaEnfocada();	
		

}
