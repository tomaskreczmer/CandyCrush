package GUI;

public class ImagenesJuegoAlternativo implements ImagenesJuego {
    protected String imagePath;

    public ImagenesJuegoAlternativo(String imagePath) {
        this.imagePath = imagePath;
    }

    @Override
    public void load() {
        // Cargar la imagen utilizando las funciones de la biblioteca gráfica para la versión gráfica
    }

    @Override
    public void display() {
        // Mostrar la imagen en la interfaz gráfica
    }
}
