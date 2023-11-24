package Animadores;

import java.awt.Image;
import java.awt.image.BufferedImage;
import javax.swing.ImageIcon;
import GUI.Celda;

/**
 * Modela el comportamiento de un animador que permite visualizar el cambio de estado de una entidad.
 * Cuando el animador comienza su animación, modifica la imagen asociada a la celda animada.
 * La imagen que se considerará para efectivizar el cambio de estado, será la que se encontraba asociada a la celda lógica al momento
 * de crear el animador.
 * Una vez finalizada la animación, el animador notificará a su manager de esta situación.
 *
 */
public class AnimadorCambioEstado implements Animador {

	protected ManejadorAnimaciones mi_manager;
	protected Celda mi_celda_animada;
	
	protected String path_img;
	
	/**
	 * Inicializa el estado interno del animador, considerando:
	 * @param m El manejador de animaciones al que le notificará el fin de la animación, cuando corresponda.
	 * @param c La celda animada.
	 */
	public AnimadorCambioEstado(ManejadorAnimaciones m, Celda c) {
		mi_manager = m;
		mi_celda_animada = c;
	}
	
	
	@Override
	public Celda get_celda_asociada() {
		return mi_celda_animada;
	}

	@Override
	public void comenzar_animacion()
	{
		int size_label = mi_celda_animada.get_size_label();
		BufferedImage imgEscalada = mi_celda_animada.getImagenRepresentativa();
		mi_celda_animada.setIcon(new ImageIcon(imgEscalada.getScaledInstance(size_label, size_label, Image.SCALE_SMOOTH)));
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
		return true;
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
	public void pausarAnimacion() {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void reanudarAnimacion() {
		// TODO Auto-generated method stub
		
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
