package GUI;

import javax.swing.ImageIcon;

/**
 * Clase que modela las distintas imagenes que puede contener una celda.
 */
public class ImagenesCelda 
{
	private ImageIcon imagenDesenfocada;
	private ImageIcon imagenDetonada;
	private ImageIcon imagenEnfocada;
	private ImageIcon imagenEnfocadaDetonada;
	
	/**
	 * Carga las imagenes dada una direccion y color pasados por parametro.
	 * @param path direccion de la imagen.
	 * @param color color de la imagen.
	 */
	public ImagenesCelda(String path, int color)
	{
		cargarImagenes(path, color);
	}
	
	private void cargarImagenes(String path, int color)
	{
		//string para determinar la ruta no encontrada.
		String fullPath = path + color + ".png";
		try
		{
			imagenDesenfocada = new ImageIcon(this.getClass().getResource(fullPath));
			fullPath = path + color + "-enfocado.png";
			imagenEnfocada = new ImageIcon(this.getClass().getResource(fullPath));
			fullPath = path + color + "-detonado.png";
			imagenDetonada = new ImageIcon(this.getClass().getResource(fullPath));
			fullPath = path + color + "-enfocado-detonado.png";
			imagenEnfocadaDetonada = new ImageIcon(this.getClass().getResource(fullPath));
		}
		catch(Exception e)
		{
			System.out.println("No se encontro la ruta: " + fullPath);
		}
	}

	public ImageIcon getImagenDesenfocada()
	{
		return imagenDesenfocada;
	}

	public ImageIcon getImagenDetonada()
	{
		return imagenDetonada;
	}

	public ImageIcon getImagenEnfocada()
	{
		return imagenEnfocada;
	}

	public ImageIcon getImagenEnfocafaDetonada()
	{
		return imagenEnfocadaDetonada;
	}
}
