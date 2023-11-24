package Entidades;

import Logica.Constantes;
import Logica.TableroDetonable;

/**
 * Modela el comportamiento de los potenciadores rayados.
 *
 */

public abstract class Rayado extends Potenciador
{
	public Rayado(int f, int c, Constantes.Color col, String path, TableroDetonable t)
	{
		super(f,c,col,"/potenciadores/rayado/" + path, t);
	}

	@Override
	public boolean match_con(Envuelto e)
	{
		return color == e.get_color();
	}
	
	public boolean match_con(Caramelo c)
	{
		return color == c.get_color();
	}
	
	public boolean match_con(Rayado r)
	{
		return color == r.get_color();
	}

}
