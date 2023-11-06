package Objetivo;

import javax.swing.ImageIcon;

import Entidades.*;
import GUI.ImagenesCelda;
import Logica.ObservadorDeDetonacion;

/**
 * Modela la clase Objetivo. Se espera que el mismo permita observar los objetivos esperados.
 * Permite ir reduciendo los objetivos a medida que se explotan las entidades.
 */
public abstract class Objetivo implements ObservadorDeDetonacion
{
	protected CentralObjetivos central;
	protected int Cantidad;
	protected String path;
	protected int sizeLabel = 30;
	protected boolean terminado = false;
	protected ImagenesCelda imagenes;
		
	public Objetivo(int cantidad, CentralObjetivos c, ImagenesCelda img)
	{
		central = c;
		Cantidad = cantidad;
		imagenes = img;
	}
	
	public boolean estaCompletado()
	{
		return Cantidad <= 0;
	}
	
	public int getSize()
	{
		return sizeLabel;
	}
	
	public String getPath()
	{
		return path;
	}
	
	public ImageIcon getImagenObjetivo()
	{
		return imagenes.getImagenDesenfocada();
	}
	
	public int getCantidad()
	{
		return Cantidad;
	}
	
	@Override
	public void seDetono(Caramelo c) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void seDetono(RayadoHorizontal r) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void seDetono(RayadoVertical r) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void seDetono(Envuelto e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void seDetono(Gelatina g) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void seDetono(TDP1 t) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void seDetono(TDP2 t) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void seDetono(Glaseado g) {
		// TODO Auto-generated method stub
		
	}
}
