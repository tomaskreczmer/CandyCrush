package Logica;

import Entidades.*;

/**
 * Modela la clase nivel. Se espera que el mismo permita observar los objetivos esperados para el nivel.
 * También se espera que permita mantener cuenta de los objetivos cumplidos y no, y que permita que el juego pueda consultar si
 * los objetivos fueron cumplimentados, para transicionar de nivel.
 *
 */
public class Nivel implements ObservadorDeDetonacion, ObjetoTemporizado
{
	
	protected int fila_inicial_jugador;
	protected int columna_inicial_jugador;
	protected Objetivo objetivo;
	protected Juego juego;
	Temporizador temporizador;
	Tablero tablero;
	private boolean terminado;
	
	public Nivel(int f, int c, Objetivo objetivo, int tiempo)
	{
		fila_inicial_jugador = f;
		columna_inicial_jugador = c;
		this.objetivo = objetivo;
		temporizador = new Temporizador(tiempo, this, false);
		objetivo.setNivel(this);
	}
	
	public Temporizador getTemporizador()
	{
		return temporizador;
	}
	
	public void setTablero(Tablero t)
	{
		tablero = t;
	}
	
	public void notificarMovimineto()
	{
		objetivo.reducir_movimientos();
	}
	
	public void setJuego(Juego j)
	{
		juego = j;
		temporizador.iniciarContador();
	}
	
	public int get_fila_inicial_jugador() {
		return fila_inicial_jugador;
	}
	
	public void notificarExplosionTDP2()
	{
		juego.finalizarJuego(false);
		temporizador.detenerContador();
		tablero.pausarLogica();
	}
	
	public void objetivoCompletado(Objetivo o)
	{
		temporizador.detenerContador();
		terminado = true;
		tablero.pausarLogica();

		juego.terminarNivel(this, true);
	}
	
	public Objetivo getObjetivo()
	{
		return objetivo;
	}
	
	public int get_columna_inicial_jugador() {
		return columna_inicial_jugador;
	}

	@Override
	public void seDetono(Caramelo c)
	{
		if(!terminado)		
		{
			objetivo.seDetono(c);
			juego.seDetono(c);
		}
		
	}
	
	@Override
	public void seDetono(RayadoHorizontal r)
	{		
		if(!terminado)		
		{
			objetivo.seDetono(r);
			juego.seDetono(r);
		}
	}

	@Override
	public void seDetono(RayadoVertical r)
	{	
		if(!terminado)		
		{
			objetivo.seDetono(r);
			juego.seDetono(r);
		}
	}

	@Override
	public void seDetono(Envuelto e)
	{
		if(!terminado)	
		{
			objetivo.seDetono(e);
			juego.seDetono(e);
		}
	}

	@Override
	public void seDetono(Gelatina g)
	{
		if(!terminado)		
		{
			objetivo.seDetono(g);
			juego.seDetono(g);
		}
	}

	@Override
	public void seDetono(TDP1 t)
	{
		if(!terminado)		
		{
			objetivo.seDetono(t);
			juego.seDetono(t);
		}
	}

	@Override
	public void seDetono(TDP2 t)
	{		
		if(!terminado)		
		{
			objetivo.seDetono(t);
			juego.seDetono(t);
		}
		
	}
	
	public void pausarNivel()
	{
		temporizador.detenerContador();
		tablero.pausarLogica();
	}
	
	public void reanudarNivel()
	{
		temporizador.reanudarContador();
		tablero.reanudarLogica();
	}

	@Override
	public void seDetono(Glaseado g)
	{	
		if(!terminado)		
		{
			objetivo.seDetono(g);
			juego.seDetono(g);
		}
	}

	@Override
	public void notificarSegundoTranscurrido()
	{
		objetivo.setTiempoRestante(Integer.toString(temporizador.segundosTranscurridos()));
	}

	@Override
	public void notificarTemporizadorTerminado()
	{
		juego.reducirVidas();
		terminado = true;
		tablero.pausarLogica();
		juego.terminarNivel(this,  false);
	}
}
