package Animadores;

import GUI.Celda;

public class AnimadorInicioNivel extends AnimadorPausable
{
	protected ManejadorAnimaciones mi_manager;
	protected Celda mi_celda_animada;
	
	protected int pos_x_destino;
	protected int pos_y_destino;
	
	protected static int cantidad = 0;
	
	protected float stepX;
	protected float stepY;
	protected int delay;
	
	protected int factorDeVelocidad;
	protected int velocidadMinima;
	
	/**
	 * Inicializa el estado del animador, considerando
	 * @param m El manejador de animaciones al que le notificará el fin de la animación, cuando corresponda.
	 * @param step La cantidad de pixels que se desplaza la Celda en cada movimiento.
	 * @param d El delay establecido entre desplazamiento y desplazamiento.
	 * @param c La celda animada.
	 */
	public AnimadorInicioNivel(ManejadorAnimaciones m, int d, Celda c, int factorVelocidad, int velocidadMinima) {
		mi_manager = m;
		mi_celda_animada = c;
		this.factorDeVelocidad = factorVelocidad;
		this.velocidadMinima = velocidadMinima;
		cantidad++;
		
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
	public void reanudarAnimacion()
	{
		pausado = false;
		synchronized(this)
		{
			notifyAll();
		}
	}
	
	@Override
	public void run()
	{		
		int size_label = mi_celda_animada.get_size_label();
		float pos_x_actual = mi_celda_animada.getX();
		float pos_y_actual = mi_celda_animada.getY();
		
		int paso_en_x = 0;
		int paso_en_y = 0;
		
		if (pos_x_actual != pos_x_destino) {
			paso_en_x = (pos_x_actual < pos_x_destino ? 1 : -1);
		}
		
		if (pos_y_actual != pos_y_destino) {
			paso_en_y = (pos_y_actual < pos_y_destino ? 1 : -1);
		}
		
		try {
			sleep(cantidad * 10);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//se calcula la distancia entre la pos_actual y pos_destino teniendo en cuenta hacia donde se produce el movimiento
		while(-paso_en_x * (pos_x_actual - pos_x_destino) > stepX || -paso_en_y * (pos_y_actual - pos_y_destino) > stepY)
		{
			stepX = (float) (Math.round((int) Math.abs(pos_x_actual - pos_x_destino)/ factorDeVelocidad));
			stepY = (float) (Math.round((int) Math.abs(pos_y_actual - pos_y_destino)/ factorDeVelocidad));
			
			if(stepX < velocidadMinima)
			{
				stepX = velocidadMinima;
			}

			if(stepY < velocidadMinima)
			{
				stepY = velocidadMinima;
			}
			
			pos_x_actual += paso_en_x * stepX;
			pos_y_actual += paso_en_y * stepY;			
			
			mi_celda_animada.setBounds((int)pos_x_actual, (int)pos_y_actual, size_label, size_label);
			
			try {
				sleep(delay);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		
		mi_celda_animada.setBounds(pos_x_destino, pos_y_destino, size_label, size_label);
		
		try {
			sleep(100);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		cantidad--;

		mi_manager.notificarse_finalizacion_animacion(this);
	}

	@Override
	public boolean mismoTipo(AnimadorCascada a)
	{
		return false;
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
	public void comenzar_animacion() 
	{
		start();
	}

	@Override
	public boolean esMismoTipo(Animador e) {
		return mismoTipo(this);
	}

	@Override
	public boolean mismoTipo(AnimadorInicioNivel a)
	{
		return true;
	}

	@Override
	public boolean mismoTipo(AnimadorAparecer a) {
		// TODO Auto-generated method stub
		return false;
	}
}

