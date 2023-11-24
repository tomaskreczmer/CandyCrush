package Entidades;

import GUI.ImagenesCelda;
import GUI.ImagenesJuego;
import Logica.Constantes;
import Logica.TableroDetonable;



public class Envuelto extends Potenciador{

	public Envuelto(int f, int c, Constantes.Color col, TableroDetonable t) {
		super(f, c, col, "/potenciadores/envuelto/", t);
	}
	
	public boolean machea(Entidad e) {
		return e.match_con(this);
	}
	
	public boolean match_con(Potenciador p) {
		return color==p.get_color();
	}
	
	public boolean match_con(Glaseado g) {
		return false;
	}
	
	public boolean match_con(Caramelo c) {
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
	public boolean esMismaRepresentacionQue(Representacion r) 
	{
		return r.mismaRepresentacion(this);
	}
	
	@Override
	public boolean mismaRepresentacion(Envuelto c)
	{
		return true;
	}
	
}
