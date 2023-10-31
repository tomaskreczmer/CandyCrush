package Logica;

import java.awt.EventQueue;
import java.util.LinkedList;

import Entidades.Caramelo;
import Entidades.Envuelto;
import Entidades.Gelatina;
import Entidades.Glaseado;
import Entidades.RayadoHorizontal;
import Entidades.RayadoVertical;
import Entidades.TDP1;
import Entidades.TDP2;
import GUI.*;

public class Juego implements ObservadorDeDetonacion
{
	
	public static String DOMINIO;
	
	public static final int ARRIBA = 15000;
	public static final int ABAJO = 15001;
	public static final int IZQUIERDA = 15002;
	public static final int DERECHA = 15003;	
	
	private final int CANTIDAD_NIVELES = 5;
	private final int CANTIDAD_VIDAS = 3;
		
	protected Ventana ventana;
	protected Nivel nivel;
	protected int vidas;
	protected int niv;
	
	protected PuntajePartida puntaje;
	
	
	public Juego()
	{
		puntaje = PuntajePartida.getInstance();
		niv=1;
		vidas=CANTIDAD_VIDAS;
		Tablero tablero = new Tablero(niv);
		Nivel nivel = GeneradorNivel.cargar_nivel_y_tablero(niv, tablero);
		ventana = new Ventana(vidas, tablero.get_filas(), tablero.get_columnas(), nivel.getObjetivo() ,tablero, puntaje.getPuntaje(), this);

		ventana.asociar_entidades_logicas_graficas(tablero);
		tablero.fijar_jugador(nivel.get_fila_inicial_jugador(), nivel.get_columna_inicial_jugador());
		nivel.setJuego(this);
		this.nivel = nivel;
	}
	
	public int getVidas() {return vidas;}
	
	public void pausarJuego()
	{
		ventana.setBloquearInput(true);
		nivel.pausarNivel();
	}
	
	public void reanudarJuego()
	{
		ventana.setBloquearInput(false);
		nivel.reanudarNivel();
		ventana.requestFocus();
	}
	
	public void reducirVidas() {vidas--;}
	
	public void terminarNivel(Nivel n, boolean exito)
	{
		ventana.setBloquearInput(true);
		ventanaCambioNivel(exito);
	}
	
	public void finalizarJuego(boolean gano)
	{
		ventana.setBloquearInput(true);
		VentanaFinJuego frame = new VentanaFinJuego(gano, this);
		frame.setVisible(true);
	}
	
	public void iniciarDeNuevo()
	{
		puntaje.reiniciarPuntaje();
		
		ventana.dispose();
		
		niv=1;
		vidas=CANTIDAD_VIDAS;
		Tablero tablero = new Tablero(niv);
		Nivel nivel = GeneradorNivel.cargar_nivel_y_tablero(niv, tablero);
		ventana = new Ventana(vidas, tablero.get_filas(), tablero.get_columnas(), nivel.getObjetivo() ,tablero, puntaje.getPuntaje(), this);

		ventana.asociar_entidades_logicas_graficas(tablero);
		tablero.fijar_jugador(nivel.get_fila_inicial_jugador(), nivel.get_columna_inicial_jugador());
		nivel.setJuego(this);
		this.nivel = nivel;
	}
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Init frame = new Init();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
	
	/**
	 * Método MAIN de lanzamiento de la APP.
	 * @param args
	 */
	public static void empezar() {
		EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                	new Juego();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
	}
	
	private void ventanaCambioNivel(boolean cambio)
	{
		ventana.setBloquearInput(true);
		VentanaNivel frame = new VentanaNivel(this,cambio);	
		
		//ventana.dispose();
		frame.setVisible(true);
	}
	
	public void siguienteNivel()
	{
		niv++;
		
		ventana.dispose();
		
		if(niv > CANTIDAD_NIVELES)
		{
			finalizarJuego(true);
		}
		else
		{
			Tablero tablero = new Tablero(niv);
			Nivel nivel = GeneradorNivel.cargar_nivel_y_tablero(niv, tablero);
			ventana = new Ventana(vidas, tablero.get_filas(), tablero.get_columnas(), nivel.getObjetivo() ,tablero, puntaje.getPuntaje(), this);

			ventana.asociar_entidades_logicas_graficas(tablero);
			tablero.fijar_jugador(nivel.get_fila_inicial_jugador(), nivel.get_columna_inicial_jugador());
			nivel.setJuego(this);
			this.nivel = nivel;
		}		
	}
	public void resetarNivel()
	{
		ventana.dispose();
		
		if(vidas>0)		//---------------------------------------------------------------------------

		{			
			Tablero tablero = new Tablero(niv);
			Nivel nivel = GeneradorNivel.cargar_nivel_y_tablero(niv, tablero);
			ventana = new Ventana(vidas, tablero.get_filas(), tablero.get_columnas(), nivel.getObjetivo() ,tablero, puntaje.getPuntaje(), this);

			ventana.asociar_entidades_logicas_graficas(tablero);
			tablero.fijar_jugador(nivel.get_fila_inicial_jugador(), nivel.get_columna_inicial_jugador());
			nivel.setJuego(this);
			this.nivel = nivel;
		}
		else
		{
			finalizarJuego(false);
		}
	}
	@Override
	public void seDetono(Caramelo c)
	{
		puntaje.seDetono(c);
		ventana.getPuntosLabel().setText(Integer.toString(puntaje.getPuntaje()));
	}
	@Override
	public void seDetono(RayadoHorizontal r)
	{
		puntaje.seDetono(r);
		ventana.getPuntosLabel().setText(Integer.toString(puntaje.getPuntaje()));
	}
	@Override
	public void seDetono(RayadoVertical r) 
	{
		puntaje.seDetono(r);
		ventana.getPuntosLabel().setText(Integer.toString(puntaje.getPuntaje()));
	}
	@Override
	public void seDetono(Envuelto e)
	{
		puntaje.seDetono(e);
		ventana.getPuntosLabel().setText(Integer.toString(puntaje.getPuntaje()));
	}
	@Override
	public void seDetono(Gelatina g) 
	{
		puntaje.seDetono(g);
		ventana.getPuntosLabel().setText(Integer.toString(puntaje.getPuntaje()));
	}
	@Override
	public void seDetono(TDP1 t)
	{
		puntaje.seDetono(t);
		ventana.getPuntosLabel().setText(Integer.toString(puntaje.getPuntaje()));
	}
	@Override
	public void seDetono(TDP2 t) 
	{
		puntaje.seDetono(t);
		ventana.getPuntosLabel().setText(Integer.toString(puntaje.getPuntaje()));
	}
	@Override
	public void seDetono(Glaseado g) 
	{
		puntaje.seDetono(g);
		ventana.getPuntosLabel().setText(Integer.toString(puntaje.getPuntaje()));
	}
}
