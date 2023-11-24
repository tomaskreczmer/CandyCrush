package Animadores;

import GUI.Celda;

/**
 * Modela el comportamiento de un animador que permite visualizar la cascada de una entidad.
 * Cuando el animador comienza su animación, se anima de forma acorde la imagen asociada.
 * Una vez finalizada la animación, el animador notificará a su manager de esta situación.
 *
 */
public class AnimadorCascada extends AnimadorPausable
{
	protected ManejadorAnimaciones mi_manager;
	protected Celda mi_celda_animada;
	
	protected int pos_x_destino;
	protected int pos_y_destino;
	
	protected int step;
	protected int delay;
	
	/**
	 * Inicializa el estado del animador, considerando
	 * @param m El manejador de animaciones al que le notificará el fin de la animación, cuando corresponda.
	 * @param step La cantidad de pixels que se desplaza la Celda en cada movimiento.
	 * @param d El delay establecido entre desplazamiento y desplazamiento.
	 * @param c La celda animada.
	 */
	public AnimadorCascada(ManejadorAnimaciones m, int step, int d, Celda c) {
		mi_manager = m;
		mi_celda_animada = c;
		
		this.step = step;
		delay = d;
		
		int size_label = mi_celda_animada.get_size_label();
		pos_x_destino = c.get_entidad_logica().getColumna() * size_label;
		pos_y_destino = c.get_entidad_logica().getFila() * size_label;		
	}
	
	@Override
	public Celda get_celda_asociada() {
		return mi_celda_animada;
	}
	
	@Override
	public void comenzar_animacion() {
		this.start();
	}
	
	@Override
	public void run()
	{		
		try
		{
			int size_label = mi_celda_animada.get_size_label();
			int pos_x_actual = mi_celda_animada.getX();
			int pos_y_actual = mi_celda_animada.getY();
			
			//podria utlizarse verlet integration, metodo de euler o runge-kutta para simular fisicas pero no es necesario tanto.
			
			//simulando gravedad, puede que los pixeles no queden justo en pos_destino, por eso -step - 10 y luego del while setBounds en pos_destino.
			while(pos_y_actual < (pos_y_destino - step - 10))
			{				
				pos_y_destino = mi_celda_animada.get_entidad_logica().getFila() * size_label;	
				
				pos_y_actual += step;
				
				mi_celda_animada.setBounds(pos_x_actual, pos_y_actual, size_label, size_label);
				
				//simula gravedad.
				step++;
				
				sleep(delay);
			}
			
			mi_celda_animada.setBounds(pos_x_destino, pos_y_destino, size_label, size_label);

			
			mi_manager.notificarse_finalizacion_animacion(this);
		}
		catch(InterruptedException e)
		{
			e.printStackTrace();
		}
		
	}

	@Override
	public boolean esMismoTipo(Animador e)
	{
		return e.mismoTipo(this);
	}

	@Override
	public boolean mismoTipo(AnimadorCascada a) 
	{
		return true;
	}

	@Override
	public boolean mismoTipo(AnimadorCambioEstado a)
	{
		return false;
	}

	@Override
	public boolean mismoTipo(AnimadorDetonacion a)
	{
		return false;
	}

	@Override
	public boolean mismoTipo(AnimadorIntercambio a)
	{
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
