package GUI;

public class ImageFactory {
	public ImagenesJuego createImage(String imagePath, String domain) {
        if ("caramelos".equalsIgnoreCase(domain)) {
            return new ImagenesJuegoCaramelos(imagePath);
        } else if ("alternativo".equalsIgnoreCase(domain)) {
            return new ImagenesJuegoAlternativo(imagePath);
        }
        return null; // Puedes manejar otros dominios según sea necesario
    }
}
