package Entidades;

import Logica.ObjetoTemporizado;
import Logica.TableroDetonable;
import Logica.Temporizador;

public abstract class EntidadConTemporizador extends Entidad implements ObjetoTemporizado
{
	protected Temporizador temporizador;
	protected int tiempoInicial;

	protected EntidadConTemporizador(int f, int c, int color, String Path, TableroDetonable t, int tiempo)
	{
		super(f, c, color, Path, t);
		tiempoInicial = tiempo;
	}
	
	public int getTiempoInicial()
	{
		return tiempoInicial;
	}
	
	public Temporizador getTemporizador()
	{
		return temporizador;
	}
	
	public void detenerTemporizador()
	{
		temporizador.detenerContador();
	}
	
	public void reanudarTemporizador()
	{
		temporizador.reanudarContador();
	}
}
