package GUI;
import Logica.Constantes;

/**
 * Clase que contiene todas las imagenes de de un dominio de juego.
 */
public abstract class ImagenesJuego 
{
	//imagenesCaramelo hace referencia a las entidades de la clase caramelo y no un caramelo en si.
	protected ImagenesCelda[] imagenesCaramelo;
	protected ImagenesCelda[] imagenesEnvuelto;
	protected ImagenesCelda[] imagenesRayadoVertical;
	protected ImagenesCelda[] imagenesRayadoHorizontal;
	protected ImagenesCelda[] imagenesTDP1;
	
	protected ImagenesCelda imagenesTDP2;
	protected ImagenesCelda imagenesGelatina;
	protected ImagenesCelda imagenesGlaseado;
	protected ImagenesCelda imagenesTransparente;
	
	/**
	 * Se encarga de generar los arreglos para posteriormente ser llenados.
	 */
	protected ImagenesJuego()
	{
		//por simplicidad los arreglos no contienen elemenos en la primera posicion,
		//ya que la codificaion de colores empieza desde el cero.
		int cantidad = Constantes.CANTIDAD_COLORES;
		imagenesCaramelo = new ImagenesCelda[cantidad];
		imagenesEnvuelto = new ImagenesCelda[cantidad];
		imagenesRayadoVertical = new ImagenesCelda[cantidad];
		imagenesRayadoHorizontal = new ImagenesCelda[cantidad];
		imagenesTDP1 = new ImagenesCelda[cantidad];
	}
	
	protected void cargarImagenes(String dominio)
	{
		//generacion de las rutas de archivo de las imagenes.
		String basePath = "/imagenes/" + dominio;
		String caramelosPath = basePath + "/caramelos/";
		String TDP2Path = basePath + "/especiales/TDP2/";
		String gelatinaPath = basePath + "/gelatina/";
		String glaseadoPath = basePath + "/glaseados/";
		String envueltoPath = basePath + "/potenciadores/envuelto/";
		String rayadoHorizontalPath = basePath + "/potenciadores/rayado/horizontal/";
		String rayadoVerticalPath = basePath + "/potenciadores/rayado/vertical/";
		String TDP1Path = basePath + "/potenciadores/TDP1/";
		
		//generacion de arreglos a partir de las rutas.
		generarArregloImagenes(imagenesCaramelo, caramelosPath);
		generarArregloImagenes(imagenesEnvuelto, envueltoPath);
		generarArregloImagenes(imagenesRayadoVertical, rayadoVerticalPath);
		generarArregloImagenes(imagenesRayadoHorizontal, rayadoHorizontalPath);
		generarArregloImagenes(imagenesTDP1, TDP1Path);
		
		imagenesTDP2 = new ImagenesCelda(TDP2Path, Constantes.Color.SIN_COLOR);
		imagenesGelatina = new ImagenesCelda(gelatinaPath, Constantes.Color.GELATINA);
		imagenesGlaseado = new ImagenesCelda(glaseadoPath, Constantes.Color.SIN_COLOR);
		imagenesTransparente = new ImagenesCelda("/imagenes/", Constantes.Color.TRANSPARENTE);
	}
	
	private void generarArregloImagenes(ImagenesCelda[] arregloImagenes, String path)
	{
		for(int i = 0; i < Constantes.CANTIDAD_COLORES; i++)
		{
			arregloImagenes[i] = new ImagenesCelda(path, Constantes.obtenerColorCodificado(i));
		}
	}
	
	public ImagenesCelda getImagenesCaramelo(Constantes.Color color) 
	{		
		return imagenesCaramelo[Constantes.obtenerCodificacionDeColor(color)];
	}
	
	public ImagenesCelda getImagenesTDP2() 
	{
		return imagenesTDP2;
	}
	
	public ImagenesCelda getImagenesTDP1(Constantes.Color color) 
	{
		return imagenesTDP1[Constantes.obtenerCodificacionDeColor(color)];
	}
	
	public ImagenesCelda getImagenesGelatina() 
	{
		return imagenesGelatina;
	}
	
	public ImagenesCelda getImagenesGlaseado()
	{
		return imagenesGlaseado;
	}
	
	public ImagenesCelda getImagenesEnvuelto(Constantes.Color color) 
	{
		return imagenesEnvuelto[Constantes.obtenerCodificacionDeColor(color)];
	}
	
	public ImagenesCelda getImagenesRayadoVertical(Constantes.Color color) 
	{
		return imagenesRayadoVertical[Constantes.obtenerCodificacionDeColor(color)];
	}
	
	public ImagenesCelda getImagenesRayadoHorizontal(Constantes.Color color) 
	{
		return imagenesRayadoHorizontal[Constantes.obtenerCodificacionDeColor(color)];
	}

	public ImagenesCelda getImagenesTransparente() 
	{
		return imagenesTransparente;
	}
}
