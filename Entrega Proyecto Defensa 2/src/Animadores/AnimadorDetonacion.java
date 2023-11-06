package Animadores;

import java.awt.Image;
import java.awt.Rectangle;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import GUI.Celda;

/**
 * Modela el comportamiento de un animador que permite visualizar la detonaicion de una entidad.
 * Cuando el animador comienza su animación, modifica la imagen asociada a la celda animada.
 * Una vez finalizada la animación, el animador notificará a su manager de esta situación.
 *
 */
public class AnimadorDetonacion extends AnimadorPausable
{

	protected ManejadorAnimaciones mi_manager;
	protected Celda mi_celda_animada;
	
	protected String path_img;
	
	/**
	 * Inicializa el estado interno del animador, considerando:
	 * @param m El manejador de animaciones al que le notificará el fin de la animación, cuando corresponda.
	 * @param c La celda animada.
	 */
	public AnimadorDetonacion(ManejadorAnimaciones m, Celda c)
	{
		mi_manager = m;
		mi_celda_animada = c;		
	}
	
	
	@Override
	public Celda get_celda_asociada() {
		return mi_celda_animada;
	}
	
	@Override
	public void run()
	{		
		int size_label = mi_celda_animada.get_size_label();
		
		int sizeActual = (int) mi_celda_animada.getSize().getHeight();
		float x = mi_celda_animada.getBounds().x;
		
		ImageIcon imagen = mi_celda_animada.getImagenesCelda().getImagenDesenfocada();			
		Image imagenEscalada = imagen.getImage().getScaledInstance(size_label, size_label, Image.SCALE_FAST);
		Icon iconoEscalado = new ImageIcon(imagenEscalada);
		mi_celda_animada.setIcon(iconoEscalado);
		
		int delta = 1;
		//parte para agrandar la imagen.
		while(sizeActual < 65)
		{
			imagenEscalada = imagen.getImage().getScaledInstance(sizeActual, sizeActual, Image.SCALE_REPLICATE);
			iconoEscalado = new ImageIcon(imagenEscalada);
			mi_celda_animada.setIcon(iconoEscalado);
			Rectangle r = mi_celda_animada.getBounds();
			x -= ((float)delta) / 2;
			r.x = (int) x;
			mi_celda_animada.setBounds(r);
			
			try {
				sleep(10);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			sizeActual += delta;
		}	
		
		try {
			sleep(300);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
		
		//parte para desvanecer la imagen
		while(sizeActual > 1)
		{
			imagenEscalada = imagen.getImage().getScaledInstance(sizeActual, sizeActual, Image.SCALE_FAST);
			iconoEscalado = new ImageIcon(imagenEscalada);
			mi_celda_animada.setIcon(iconoEscalado);
			Rectangle r = mi_celda_animada.getBounds();
			x += ((float)delta) / 2;
			r.x = (int) x;
			mi_celda_animada.setBounds(r);
			
			try {
				sleep(20);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			delta++;
			sizeActual -= delta;
		}		       
        
		mi_manager.notificarse_finalizacion_animacion(this);
	}
	
	@Override
	public synchronized void comenzar_animacion()
	{	
		start();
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
