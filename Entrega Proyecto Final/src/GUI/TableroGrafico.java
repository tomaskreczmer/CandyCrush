package GUI;

import Entidades.Entidad;

/**
 * Intefaz que define el comportamiento de el tablero grafico, el cual se comunica con el tablero logico.
 * 
 */
public interface TableroGrafico
{
	/**
	 * Se le notifica al tablero grafico que las siguientes animaciones van a ser consideradas en otra historia.
	 */
	public void notificarHistoria();
	
	public void asociar_entidad_logica_grafica(Entidad e);
	
	public void asociar_entidad_logica_grafica_vacia(Entidad e);
	
	public void eliminar_entidad_grafica(Entidad e);
	
	public void crearEntidadEspecial(Entidad e);
	
}
