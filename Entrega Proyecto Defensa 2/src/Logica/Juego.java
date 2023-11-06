package Logica;

import GUI.*;
import Input.InputJuego;

public class Juego implements ObjetoPausable
{	
	//constantes responsables de codificar la direccion de un movimiento en un tablero.
	public static final int ARRIBA = 15000;
	public static final int ABAJO = 15001;
	public static final int IZQUIERDA = 15002;
	public static final int DERECHA = 15003;	
	
	//constantes responsables de determinar condiciones iniciales y finales del juego.
	private final int CANTIDAD_NIVELES = 5;
	private final int CANTIDAD_VIDAS = 3;
	private final int NIVEL_INICIAL = 1;
		
	protected int vidasRestantes;
	protected int nivelActual;
	
	protected VentanaPrincipal ventanaPrincipal;
	protected PuntajesManager puntajesManager;
	
	public Juego()
	{		
		nivelActual = NIVEL_INICIAL;
		vidasRestantes = CANTIDAD_VIDAS;
	}
	
	//------------------------------------------------------------------COMANDOS------------------------------------------------------------------//
	
	/**
	 * Inicia la creacion de objetos para empezar a jugar un nivel, luego se inicia el nivel generado.
	 * @param partidaGrafica GUI resposable de mostrar datos y objetivos del nivel.
	 * @param ventanaPrincipal ventana principal a la cual se le pedira que se abran distinta ventanas.
	 * @param nivelAIniciar entero que representa el nivel a generar.
	 */
	public void generarJuego(PartidaGrafica partidaGrafica, VentanaPrincipal ventanaPrincipal, int nivelAIniciar)
	{	
		puntajesManager = PuntajesManager.getInstance();
		this.ventanaPrincipal = ventanaPrincipal;
		
		Pausador pausador = new Pausador();
		Pausador.agregarObjeto(this);
		
		Tablero tablero = new Tablero(nivelActual);
		Nivel nivel = GeneradorNivel.cargar_nivel_y_tablero(nivelActual, tablero);
		
		ventanaPrincipal.inicializar(vidasRestantes, tablero.get_filas(), tablero.get_columnas(), tablero, pausador);
		ventanaPrincipal.asociar_entidades_logicas_graficas(tablero);
		
		InputJuego.getInstance().desbloquearInput();
		nivel.iniciarNivel(partidaGrafica, this);		
	}
	
	public void notificarNivelGanado(Nivel nivel)
	{
		nivelActual++;
		
		if(nivelActual > CANTIDAD_NIVELES)
		{
			ganarJuego(nivel);
		}
		else
		{
			ventanaPrincipal.abrirVentanaNivelGanado();
		}		
	}

	public void notificarNivelPerdido(Nivel nivel)
	{
		vidasRestantes--;
		
		if(vidasRestantes == 0)
		{
			perderJuego(nivel);
		}
		else
		{
			ventanaPrincipal.abrirVentanaNivelPerdido();
		}
	}
	
	public void notificarExplosionTDP2(Nivel nivel)
	{
		vidasRestantes = 0;
		perderJuego(nivel);
	}
	
	//------------------------------------------------------------------CONSULTAS------------------------------------------------------------------//

	@Override
	public void pausar()
	{
		InputJuego.getInstance().bloquearInput();
	}

	@Override
	public void reanudar()
	{
		InputJuego.getInstance().desbloquearInput();
	}
	
	public int getNivelActual()
	{
		return nivelActual;
	}
	
	public int getNivelInicial()
	{
		return NIVEL_INICIAL;
	}
	
	public int getVidas()
	{
		return vidasRestantes;
	}	
	
	private void cargarPuntajeARanking(Nivel nivel)
	{
		puntajesManager.agregarPuntaje(nivel.getPuntaje());
	}	
	
	private void perderJuego(Nivel nivel)
	{
		cargarPuntajeARanking(nivel);
		ventanaPrincipal.abrirVentanaJuegoPerdido();
	}
	
	private void ganarJuego(Nivel nivel)
	{
		cargarPuntajeARanking(nivel);
		ventanaPrincipal.abrirVentanaJuegoGanado();
	}
}