package Logica;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

import GUI.*;
import Input.InputJuego;

public class Juego implements ObjetoPausable
{		
	//constantes responsables de determinar condiciones iniciales del juego.
	private final int CANTIDAD_VIDAS = 3;
	private final int NIVEL_INICIAL = 1;
		
	protected int vidasRestantes;
	protected int nivelActual;
	private int CANTIDAD_NIVELES;
	
	protected VentanaPrincipal ventanaPrincipal;
	protected Ranking puntajesManager;
	protected Nivel nivel;
	
	public Juego()
	{		
		// cuenta la cantidad de archivos dentro de la carpeta Niveles.
		try (Stream<Path> files = Files.list(Paths.get("src/TXT/Niveles/"))) 
		{
		    long count = files.count();
		    CANTIDAD_NIVELES = (int) count;
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
		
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
		puntajesManager = Ranking.getInstance();
		this.ventanaPrincipal = ventanaPrincipal;
		InputJuego.getInstance().bloquearInput();
		
		Pausador pausador = new Pausador();
		Pausador.agregarObjeto(this);
		
		Tablero tablero = new Tablero(nivelActual);
		nivel = GeneradorNivel.cargar_nivel_y_tablero(nivelActual, tablero, partidaGrafica);
		
		ventanaPrincipal.inicializar(vidasRestantes, tablero.getCantidadFilas(), tablero.getCantidadColumnas(), tablero, pausador);
		
		ventanaPrincipal.notificarJuegoGenerado(nivelAIniciar);
	}
	
	public void empezarJuego(PartidaGrafica partidaGrafica)
	{
		InputJuego.getInstance().desbloquearInput();
		nivel.iniciarNivel(partidaGrafica, this);	
	}
	
	public void notificarNivelTerminado(Nivel nivel)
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
	
	public void notificarNivelGanado(Nivel nivel)
	{		
		InputJuego.getInstance().bloquearInput();			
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