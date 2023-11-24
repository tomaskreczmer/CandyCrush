package Logica;

import Entidades.*;
import GUI.PartidaGrafica;
import Input.InputJuego;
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
	
	public Nivel(int nivel, int tiempo, int cantidadMov, CentralObjetivos centralObjetivo)
	{
		puntaje = PuntajePartida.getInstance();		
		movimientosRestantes = cantidadMov;
		
		temporizador = new Temporizador(tiempo, this, false);
		objetivos = centralObjetivo;		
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
				
		partida.setMovimientos(movimientosRestantes);
		partida.setVidas(juego.getVidas());
		
		actualizarPuntaje();	
		
		for(TDP2 tdp2 : tablero.getListaTDP2())
		{
			tdp2.iniciarTemporizador();
		}
		
		tablero.enfocarPosicion(fila_inicial_jugador, columna_inicial_jugador);
		InputJuego.getInstance().desbloquearInput();
	}
	
	public void notificarObjetivosCompletados()
	{
		terminado = true;

		temporizador.pausar();
		tablero.pausarTemporizadores();

		juego.notificarNivelGanado(this);
	}
	
	public void notificarExplosionTDP2()
	{
		terminado = true;
		
		temporizador.pausar();
		tablero.pausar();
		
		partida.setVidas(0);
		
		juego.notificarExplosionTDP2(this);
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
		puntaje.seDetono(c);
		actualizarPuntaje();

		if(!terminado)		
		{
			objetivos.seDetono(c);
		}		
	}
	
	@Override
	public void seDetono(RayadoHorizontal r)
	{		
		puntaje.seDetono(r);
		actualizarPuntaje();

		if(!terminado)		
		{
			objetivos.seDetono(r);
		}
	}

	@Override
	public void seDetono(RayadoVertical r)
	{	
		puntaje.seDetono(r);
		actualizarPuntaje();

		if(!terminado)		
		{
			objetivos.seDetono(r);
		}
	}
	
	public void notificarTableroEstable()
	{
		if(terminado)
			juego.notificarNivelTerminado(this);
	}

	@Override
	public void seDetono(Envuelto e)
	{
		puntaje.seDetono(e);
		actualizarPuntaje();

		if(!terminado)	
		{
			objetivos.seDetono(e);
		}
	}

	@Override
	public void seDetono(Gelatina g)
	{
		puntaje.seDetono(g);
		actualizarPuntaje();

		if(!terminado)		
		{
			objetivos.seDetono(g);
		}
	}

	@Override
	public void seDetono(TDP1 t)
	{
		puntaje.seDetono(t);
		actualizarPuntaje();

		if(!terminado)		
		{
			objetivos.seDetono(t);
		}
	}

	@Override
	public void seDetono(TDP2 t)
	{		
		puntaje.seDetono(t);
		actualizarPuntaje();

		if(!terminado)		
		{
			objetivos.seDetono(t);
		}
		
	}

	@Override
	public void seDetono(Glaseado g)
	{	
		puntaje.seDetono(g);
		actualizarPuntaje();

		if(!terminado)		
		{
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
		partida.setPuntos(puntaje.getPuntaje());
	}
	
	public PuntajePartida getPuntaje()
	{
		return puntaje;
	}
}