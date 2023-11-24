package GUI;

import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import Logica.Constantes;

/**
 * Clase que modela las distintas imagenes que puede contener una celda.
 */
public class ImagenesCelda 
{
	private BufferedImage imagenDesenfocada;
	private BufferedImage imagenDetonada;
	private BufferedImage imagenEnfocada;
	private BufferedImage imagenEnfocadaDetonada;
	
	/**
	 * Carga las imagenes dada una direccion y color pasados por parametro.
	 * @param path direccion de la imagen.
	 * @param color color de la imagen.
	 */
	public ImagenesCelda(String path, Constantes.Color color)
	{
		cargarImagenes("src/" + path, color);
	}
	
	private void cargarImagenes(String path, Constantes.Color color)
	{
		//string para determinar la ruta no encontrada.
		String fullPath = path + color + ".png";
		File archivo;
		
		try
		{			
			archivo = new File(fullPath);
			imagenDesenfocada = ImageIO.read(archivo);
			
			fullPath = path + color + "-enfocado.png";
			archivo = new File(fullPath);
			imagenEnfocada = ImageIO.read(archivo);
			
			fullPath = path + color + "-detonado.png";
			archivo = new File(fullPath);
			imagenDetonada = ImageIO.read(archivo);
			
			fullPath = path + color + "-enfocado-detonado.png";
			archivo = new File(fullPath);
			imagenEnfocadaDetonada = ImageIO.read(archivo);
		}
		catch(Exception e)
		{
			System.out.println("No se encontro la ruta: " + fullPath);
		}
	}

	public BufferedImage getImagenDesenfocada()
	{
		return imagenDesenfocada;
	}

	public BufferedImage getImagenDetonada()
	{
		return imagenDetonada;
	}

	public BufferedImage getImagenEnfocada()
	{
		return imagenEnfocada;
	}

	public BufferedImage getImagenEnfocafaDetonada()
	{
		return imagenEnfocadaDetonada;
	}
}
