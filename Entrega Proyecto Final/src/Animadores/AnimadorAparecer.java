package Animadores;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;

import javax.swing.ImageIcon;

import GUI.Celda;

public class AnimadorAparecer extends AnimadorPausable
{
	protected ManejadorAnimaciones mi_manager;
	protected Celda mi_celda_animada;
	
	protected String path_img;
	
	/**
	 * Inicializa el estado interno del animador, considerando:
	 * @param m El manejador de animaciones al que le notificará el fin de la animación, cuando corresponda.
	 * @param c La celda animada.
	 */
	public AnimadorAparecer(ManejadorAnimaciones m, Celda c)
	{
		mi_manager = m;
		mi_celda_animada = c;		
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
		try 
		{
			sleep(1000);
		} catch (InterruptedException e) 
		{
			e.printStackTrace();
		}
		
		int sizeActual = 1;
		// deplazamientoDeEscalado se usa para mover la imagen a la vez que se escala 
		// ya que al escalar se mueve visualmente.
		float deplazamientoDeEscalado = mi_celda_animada.getBounds().x + (mi_celda_animada.get_size_label() / 2);
		Rectangle posicionDeCelda = mi_celda_animada.getBounds();

		
		BufferedImage imagenCelda = mi_celda_animada.getImagenesCelda().getImagenDesenfocada();		
		int delta = 4;
		
		while(sizeActual <= mi_celda_animada.get_size_label())
		{
			mi_celda_animada.setIcon(new ImageIcon(escalarImagen(imagenCelda, sizeActual, sizeActual)));
			posicionDeCelda = mi_celda_animada.getBounds();
			deplazamientoDeEscalado -= ((float)delta) / 2;
			posicionDeCelda.x = (int) deplazamientoDeEscalado;
			mi_celda_animada.setBounds(posicionDeCelda);
			
			try 
			{
				sleep(20);
			} catch (InterruptedException e) 
			{
				e.printStackTrace();
			}
			
			sizeActual += delta;
		}		       
        
		int fila = mi_celda_animada.get_entidad_logica().getFila() * mi_celda_animada.get_size_label();
		int columna = mi_celda_animada.get_entidad_logica().getColumna() * mi_celda_animada.get_size_label();
		
		mi_celda_animada.setBounds(columna, fila, mi_celda_animada.get_size_label(), mi_celda_animada.get_size_label());
		mi_celda_animada.setIcon(new ImageIcon(escalarImagen(imagenCelda, mi_celda_animada.get_size_label(), mi_celda_animada.get_size_label())));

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
		
		grafico.drawImage(imagen, 0, 0, ancho, alto, null);
		
		return imagenEscalada;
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
		return true;
	}

}
