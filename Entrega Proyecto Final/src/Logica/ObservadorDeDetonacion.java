package Logica;

import Entidades.*;

public interface ObservadorDeDetonacion
{
	public void seDetono(Caramelo c);
	
	public void seDetono(RayadoHorizontal r);
	
	public void seDetono(RayadoVertical r);

	public void seDetono(Envuelto e);

	public void seDetono(Gelatina g);

	public void seDetono(TDP1 t);
	
	public void seDetono(TDP2 t);
	
	public void seDetono(Glaseado g);
}
