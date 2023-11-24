package Animadores;

public abstract class AnimadorPausable extends Thread implements Animador
{
	boolean pausado = false;
	
	@Override
	public void pausarAnimacion()
	{
		pausado = true;
	}

	@Override
	public void reanudarAnimacion()
	{
		pausado = false;
	}
}
