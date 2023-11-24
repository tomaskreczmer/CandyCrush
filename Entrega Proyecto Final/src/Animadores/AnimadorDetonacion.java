package Animadores;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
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
		int sizeActual = mi_celda_animada.get_size_label();
		// deplazamientoDeEscalado se usa para mover la imagen a la vez que se escala 
		// ya que al escalar se mueve visualmente.
		float deplazamientoDeEscalado = mi_celda_animada.getBounds().x;
		Rectangle posicionDeCelda = mi_celda_animada.getBounds();

		
		BufferedImage imagenCelda = mi_celda_animada.getImagenesCelda().getImagenDesenfocada();		
		int delta = 1;
		
		while(sizeActual < 65)
		{
			mi_celda_animada.setIcon(new ImageIcon(escalarImagen(imagenCelda, sizeActual, sizeActual)));
			posicionDeCelda = mi_celda_animada.getBounds();
			
			deplazamientoDeEscalado -= ((float)delta) / 2;
			posicionDeCelda.x = (int) deplazamientoDeEscalado;
			mi_celda_animada.setBounds(posicionDeCelda);
			
			try 
			{
				sleep(10);
			}
			catch (InterruptedException e) 
			{
				e.printStackTrace();
			}
			
			sizeActual += delta;
		}	
		
		try 
		{
			sleep(300);
		} 
		catch (InterruptedException e) 
		{
			e.printStackTrace();
		}	
		
		while(sizeActual > 1)
		{
			mi_celda_animada.setIcon(new ImageIcon(escalarImagen(imagenCelda, sizeActual, sizeActual)));
			posicionDeCelda = mi_celda_animada.getBounds();
			deplazamientoDeEscalado += ((float)delta) / 2;
			posicionDeCelda.x = (int) deplazamientoDeEscalado;
			mi_celda_animada.setBounds(posicionDeCelda);
			
			try 
			{
				sleep(20);
			} catch (InterruptedException e) 
			{
				e.printStackTrace();
			}
			
			delta++;
			sizeActual -= delta;
		}		       
        
		mi_manager.notificarse_finalizacion_animacion(this);
	}
	
	/*
	 * metodo para hacer mas eficiente el escalado de una imagen
	 */
	private BufferedImage escalarImagen(BufferedImage imagen, int ancho, int alto)
	{
		BufferedImage imagenEscalada = new BufferedImage(ancho, alto, imagen.getType());
		Graphics2D grafico = imagenEscalada.createGraphics();
		
		// opciones para acelerar el proceso de escalado.
		grafico.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR);
		grafico.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_OFF);
		grafico.setRenderingHint(RenderingHints.KEY_ALPHA_INTERPOLATION,RenderingHints.VALUE_ALPHA_INTERPOLATION_SPEED);
		
		grafico.drawImage(imagen, 0, 0, ancho, alto, null);
		
		return imagenEscalada;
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
