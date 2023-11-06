package Logica;

import Entidades.*;
import GUI.PartidaGrafica;
import GUI.VentanaPrincipal;
import Objetivo.CentralObjetivos;

public class Nivel implements ObservadorDeDetonacion, ObjetoTemporizado
{	
	private CentralObjetivos objetivos;
	private Temporizador temporizador;
	private PuntajePartida puntaje;
	private PartidaGrafica partida;
	private Tablero tablero;
	private Juego juego;
	
	private int movimientosRestantes = 0;
	private int fila_inicial_jugador = 3;
	private int columna_inicial_jugador = 3;
	
	private boolean terminado = false;
	
	public Nivel(int nivel, int tiempo, int cantidadMov)
	{
		puntaje = PuntajePartida.getInstance();		
		movimientosRestantes = cantidadMov;
		
		temporizador = new Temporizador(tiempo, this, false);
		objetivos = new CentralObjetivos(nivel, this, VentanaPrincipal.getImagenesDelJuego());		
	}
	
	//------------------------------------------------------------------COMANDOS------------------------------------------------------------------//
	
	public void setTablero(Tablero t)
	{
		tablero = t;
	}
	
	public void notificarMovimiento()
	{
		partida.setMovimientos(--movimientosRestantes);
		
		if(movimientosRestantes <= 0)
		{
			juego.notificarNivelPerdido(this);
		}
	}
	
	public void iniciarNivel(PartidaGrafica partida, Juego juego)
	{
		this.juego = juego;
		this.partida = partida;
		
		temporizador.iniciarContador();		
		Pausador.agregarObjeto(temporizador);
		
		objetivos.setPartidaGrafica(partida);
		
		partida.setMovimientos(movimientosRestantes);
		partida.setVidas(juego.getVidas());
		
		actualizarPuntaje();	
		
		tablero.mover_jugador_auxiliar(fila_inicial_jugador, columna_inicial_jugador);
	}
	
	public void notificarObjetivosCompletados()
	{
		terminado = true;

		temporizador.pausar();
		tablero.pausar();

		juego.notificarNivelGanado(this);
	}
	
	public void notificarExplosionTDP2()
	{
		terminado = true;
		
		temporizador.pausar();
		tablero.pausar();
		
		partida.setVidas(juego.getVidas() - 1);
		
		juego.notificarNivelPerdido(this);
	}

	@Override
	public void notificarTemporizadorTerminado()
	{
		terminado = true;
		
		partida.setVidas(juego.getVidas() - 1);

		tablero.pausar();
		
		juego.notificarNivelPerdido(this);
	}
	
	//------------------------------------------------------------------CONSULTAS------------------------------------------------------------------//
	
	@Override
	public void seDetono(Caramelo c)
	{
		if(!terminado)		
		{
			puntaje.seDetono(c);
			actualizarPuntaje();
			objetivos.seDetono(c);
		}		
	}
	
	@Override
	public void seDetono(RayadoHorizontal r)
	{		
		if(!terminado)		
		{
			puntaje.seDetono(r);
			actualizarPuntaje();
			objetivos.seDetono(r);
		}
	}

	@Override
	public void seDetono(RayadoVertical r)
	{	
		if(!terminado)		
		{
			puntaje.seDetono(r);
			actualizarPuntaje();
			objetivos.seDetono(r);
		}
	}

	@Override
	public void seDetono(Envuelto e)
	{
		if(!terminado)	
		{
			puntaje.seDetono(e);
			actualizarPuntaje();
			objetivos.seDetono(e);
		}
	}

	@Override
	public void seDetono(Gelatina g)
	{
		if(!terminado)		
		{
			puntaje.seDetono(g);
			actualizarPuntaje();
			objetivos.seDetono(g);
		}
	}

	@Override
	public void seDetono(TDP1 t)
	{
		if(!terminado)		
		{
			puntaje.seDetono(t);
			actualizarPuntaje();
			objetivos.seDetono(t);
		}
	}

	@Override
	public void seDetono(TDP2 t)
	{		
		if(!terminado)		
		{
			puntaje.seDetono(t);
			actualizarPuntaje();
			objetivos.seDetono(t);
		}
		
	}

	@Override
	public void seDetono(Glaseado g)
	{	
		if(!terminado)		
		{
			puntaje.seDetono(g);
			actualizarPuntaje();
			objetivos.seDetono(g);
		}
	}

	@Override
	public void notificarSegundoTranscurrido()
	{
		partida.setTiempo(temporizador.segundosTranscurridos());
	}
	
	private void actualizarPuntaje()
	{
		if(!terminado)
			partida.setPuntos(puntaje.getPuntaje());
	}
	
	public PuntajePartida getPuntaje()
	{
		return puntaje;
	}
}