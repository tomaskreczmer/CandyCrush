package Animadores;

import GUI.Celda;

/**
 * Animador que se no tiene una animacion ligada, pero es responsable de notificar al centro de animaciones
 * que todas las animaciones han terminado, luego de un cierto tiempo.
 * 
 * Este animador debe ser creado y comenzado luego de ejecutar todas las animaciones que no son vacias.
 */
public class AnimadorVacio extends AnimadorPausable
{
	private int delay;
	CentralAnimaciones central;
	
	public AnimadorVacio(int d, CentralAnimaciones c)
	{
		delay = d;			
		central = c;
	}

	@Override
	public Celda get_celda_asociada() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void comenzar_animacion()
	{
		start();
	}
	
	@Override
	public void run()
	{
		try {
			sleep(delay);
			central.notificarseFinAnimaciones();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public boolean esMismoTipo(Animador e) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean mismoTipo(AnimadorCascada a) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean mismoTipo(AnimadorCambioEstado a) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean mismoTipo(AnimadorDetonacion a) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean mismoTipo(AnimadorIntercambio a) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean mismoTipo(AnimadorInicioNivel a) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean mismoTipo(AnimadorAparecer a) {
		// TODO Auto-generated method stub
		return false;
	}

}
