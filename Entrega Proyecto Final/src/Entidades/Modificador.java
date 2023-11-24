package Entidades;

import Logica.Constantes.Color;
import Logica.TableroDetonable;

public abstract class Modificador extends Entidad
{

	protected Modificador(int f, int c, Color color, TableroDetonable t) 
	{
		super(f, c, color, t);
	}
}
