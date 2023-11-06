package Entidades;

import GUI.EntidadGrafica;
import Logica.EntidadLogica;
import Logica.TableroDetonable;

/**
 * Generaliza el comportamiento estándar de todas las entidades que forman parte del tablero.
 *
 */
public abstract class Entidad implements EntidadLogica, Enfocable, Intercambiable, Matchable, Detonable, DetonableEnIntercambio
{
	public String DEBUG_NAME = "";
	
	
	
	protected int fila;
	protected int columna;
	protected int color;
	
	protected boolean enfocada;
	protected boolean detonada;
	
	protected TableroDetonable tablero;
	
	protected String [] imagenes_representativas;
	protected EntidadGrafica entidad_grafica;
	
	/**
	 * Inicializa el estado interno de una entidad, considerando
	 * @param f La fila donde se ubica la entidad.
	 * @param c La columna donde se ubica la entidad.
	 * @param col El color asociado a la entidad. Se asume constante de la clase Color.
	 * @param path_img Ruta donde se encuentran todas las imágenes asociadas a la entidad creada.
	 */
	protected Entidad(int f, int c, int col, TableroDetonable t) {
		fila = f;
		columna = c;
		color = col;
		enfocada = false;
		detonada = false;
		tablero = t;
	}
	
	/**
	 * Vincula el elemento con su entidad gráfica asociada.
	 * @param e Entidad gráfica que se encuentra asociada al elemento.
	 */
	public void set_entidad_grafica(EntidadGrafica e) {
		entidad_grafica = e;
	}
	
	public void crearCascada()
	{		
		fila = -1;
		cambiar_posicion(0, columna);
	}
	
	public EntidadGrafica getEntGrafica() {
		return entidad_grafica;
	}
		
	/**
	 * Retorna la fila donde se ubica la entidad.
	 */
	public int get_fila() {
		return fila;
	}
	
	@Override
	public String debug_name() {
		// TODO Auto-generated method stub
		return DEBUG_NAME;
	}
	
	/**
	 * Retorna la columna donde se ubica la entidad.
	 */
	public int get_columna() {
		return columna;
	}
	
	/**
	 * Retorna el color asociado a la entidad.
	 * @return Constante numérica que representa el color de la entidad. Se asume un valor declarado en clase Color.
	 */
	public int get_color() {
		return color;
	}
	
	@Override
	public void enfocar() {
		enfocada = true;
		entidad_grafica.notificarse_cambio_estado();
	}
	
	@Override
	public void desenfocar() {
		enfocada = false;
		entidad_grafica.notificarse_cambio_estado();
	}
	
	@Override
	public void cambiar_posicion(int nf, int nc) 
	{
		fila = nf;
		columna = nc;
		entidad_grafica.notificarse_cambio_posicion();
	}
	
	@Override
	public void intercambiar(int nf, int nc) {
		fila = nf;
		columna = nc;
		entidad_grafica.notificarse_intercambio();
	}
	
	/**
	 * Consulta si esta entidad esta detonada
	 * @return verdadero si esta detonada, falso en caso contrario.
	 */
	public boolean estaDetonada()
	{
		return detonada;
	}
	
	public boolean estaEnfocada()
	{
		return enfocada;
	}
	
	public boolean esDetonableEnIntercambio()
	{
		return false;
	}
	
	public boolean match_con(TDP1 e)
	{
		return color == e.get_color();
	}
}
