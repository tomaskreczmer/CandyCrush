package Animadores;

import java.awt.Image;

import javax.swing.Icon;
import javax.swing.ImageIcon;

import GUI.Celda;

/**
 * Modela el comportamiento de un animador que permite visualizar la detonaicion de una entidad.
 * Cuando el animador comienza su animación, modifica la imagen asociada a la celda animada.
 * Una vez finalizada la animación, el animador notificará a su manager de esta situación.
 *
 */
public class AnimadorDetonacion implements Animador
{

	protected ManejadorAnimaciones mi_manager;
	protected Celda mi_celda_animada;
	
	protected String path_img;
	
	/**
	 * Inicializa el estado interno del animador, considerando:
	 * @param m El manejador de animaciones al que le notificará el fin de la animación, cuando corresponda.
	 * @param c La celda animada.
	 */
	public AnimadorDetonacion(ManejadorAnimaciones m, Celda c) {
		mi_manager = m;
		mi_celda_animada = c;
		
		path_img = c.get_entidad_logica().get_imagen_representativa();
	}
	
	
	@Override
	public Celda get_celda_asociada() {
		return mi_celda_animada;
	}

	@Override
	public void comenzar_animacion()
	{	
		try
		{
			int size_label = mi_celda_animada.get_size_label();
			ImageIcon imgIcon = new ImageIcon(this.getClass().getResource(path_img));
			Image imgEscalada = imgIcon.getImage().getScaledInstance(size_label, size_label, Image.SCALE_SMOOTH);
			Icon iconoEscalado = new ImageIcon(imgEscalada);
			mi_celda_animada.setIcon(iconoEscalado);
		}
		catch(Exception e)
		{
			System.out.println("Se intento leer la imagen: " + path_img);
			e.printStackTrace();
		}
		
		
		
		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		mi_manager.notificarse_finalizacion_animacion(this);
	}


	@Override
	public boolean esMismoTipo(Animador e)
	{
		return e.mismoTipo(this);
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
		return true;
	}


	@Override
	public boolean mismoTipo(AnimadorIntercambio a)
	{
		return false;
	}
}
