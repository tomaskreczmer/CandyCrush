package GUI;

import java.awt.Image;
import java.awt.image.BufferedImage;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

import Animadores.AnimadorDeEntidades;
import Entidades.Entidad;
import Logica.EntidadLogica;

/**
 * Modela el comportamiento de las celdas que formarán parte de la ventana y que permitirán visualizar gráficamente a una EntidadLogica.
 *
 */
@SuppressWarnings("serial")
public class Celda extends JLabel implements EntidadGrafica {
	
	protected EntidadLogica entidad_logica;
	protected int size_label;
	protected AnimadorDeEntidades animador;
	protected ImagenesCelda imagenes;
	
	/**
	 * Incicializa el estado interno de una celda, considerando
	 * @param v La ventana a la que le solcitará animar cambios de estados o de posición, cuando la entidad lógica sí lo indique. 
	 * @param e La entidad lógica que será representada con este elemento, y que notificará de cualquier cambio que requiera una actualización
	 * desde la visión gráfica del mismo.
	 * @param s El tamaño asociado a las JLabels que contienen las imágenes de todas las entidades lógicas de la aplicación.
	 */
	public Celda(AnimadorDeEntidades a, Entidad e, int s, ImagenesJuego imagenesDelJuego) {
		super();
		animador = a;
		entidad_logica = e;
		size_label = s;
		setBounds(e.getColumna()*size_label, e.getFila()*size_label, size_label, size_label);
		imagenes = e.elegirImagenes(imagenesDelJuego);
		cambiar_imagen(getImagenRepresentativa());	
	}
	
	public Celda(AnimadorDeEntidades a, Entidad e, int s, ImagenesJuego imagenesDelJuego, int x, int y)
	{
		super();
		animador = a;
		entidad_logica = e;
		size_label = s;
		setBounds(x * size_label, y * size_label, size_label, size_label);
		imagenes = e.elegirImagenes(imagenesDelJuego);
		cambiar_imagen(getImagenRepresentativa());	
	}
	
	protected Celda()
	{
		super();
	}
	
	public BufferedImage getImagenRepresentativa()
	{
		BufferedImage imagen = null;

		int indice = 0;
		indice += (entidad_logica.estaEnfocada() ? 1 : 0);
		indice += (entidad_logica.estaDetonada() ? 2 : 0);
		
		switch(indice)
		{
			case 0:
				imagen = imagenes.getImagenDesenfocada();
			break;
			case 1:
				imagen = imagenes.getImagenEnfocada();
			break;
			case 2:
				imagen = imagenes.getImagenDetonada();
			break;
			case 3:
				imagen = imagenes.getImagenEnfocafaDetonada();
			break;
		};
		
		return imagen;
	}
	
	public ImagenesCelda getImagenesCelda()
	{
		return imagenes;
	}
	
	@Override
	public void notificarse_cambio_estado()
	{
		animador.animar_cambio_estado(this);
	}
	
	@Override
	public void notificarse_cambio_posicion()
	{
		animador.animar_cascada(this);
	}
	
	/**
	 * Obtiene la entidad lógica asociada a la entidad gráfica.
	 * @return La entidad lógica asociada.
	 */
	public EntidadLogica get_entidad_logica() {
		return entidad_logica;
	}
	
	/**
	 * Obtiene el tamaño asociado a la JLabel que representa la celda.
	 * @return El tamaño asociado.
	 */
	public int get_size_label() {
		return size_label;
	}
	
	/**
	 * Permite cambiar la imagen asociada a la celda, a partir de una ruta que especifica la ubicación de la nueva imagen.
	 * @param i Ruta hacia la nueva imagen a establecer por sobre la celda.
	 */
	protected void cambiar_imagen(BufferedImage imagen) 
	{
		Image imgEscalada = imagen.getScaledInstance(size_label, size_label, Image.SCALE_SMOOTH);
		Icon iconoEscalado = new ImageIcon(imgEscalada);
		setIcon(iconoEscalado);		
	}

	@Override
	public void notificarse_intercambio()
	{
		animador.animar_intercambio(this);
	}

	@Override
	public void notificarse_detonacion()
	{
		animador.animar_detonacion(this);	
	}

	@Override
	public void animarAparicion() 
	{
		animador.animarAparecerCelda(this);
	}
}
