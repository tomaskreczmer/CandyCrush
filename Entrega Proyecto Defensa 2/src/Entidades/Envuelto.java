package Entidades;

import GUI.ImagenesCelda;
import GUI.ImagenesJuego;
import Logica.TableroDetonable;

/**
 * Modela el comportamiento de los potenciadores rayados.
 *
 */

public class Envuelto extends Potenciador{

	public Envuelto(int f, int c, int col, TableroDetonable t) {
		super(f, c, col, "/potenciadores/envuelto/", t);
		DEBUG_NAME = "envuelto";
	}
	
	public boolean machea(Entidad e) {
		return e.match_con(this);
	}
	
	public boolean match_con(Potenciador p) {
		// To DO: implementar la funcionalidad que chequea el match
		return color==p.get_color() || color == p.color - 10;
	}
	
	public boolean match_con(Glaseado g) {
		// To DO: implementar la funcionalidad que chequea el match
		return false;
	}
	
	public boolean match_con(Caramelo c) {
		// To DO: implementar la funcionalidad que chequea el match
		return color==c.get_color();
	}
	
	@Override
	public void detonar()
	{
		if(!detonada)
		{
			detonada = true;
			entidad_grafica.notificarse_detonacion();
			tablero.detonarAlrededor(this, 1);
			tablero.seDetono(this);
		}
	}

	@Override
	public boolean match_con(Envuelto e) {
		// TODO Auto-generated method stub
		return color==e.get_color();
	}

	@Override
	public ImagenesCelda elegirImagenes(ImagenesJuego imagenesDelJuego) 
	{
		return imagenesDelJuego.getImagenesEnvuelto(color);
	}

	@Override
	public String debug_name() {
		// TODO Auto-generated method stub
		return DEBUG_NAME;
	}
	

	
}
